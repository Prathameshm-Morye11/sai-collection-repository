package com.demo.application.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.application.bean.CreateReportReqBean;
import com.demo.application.bean.CreateReportResBean;
import com.demo.application.bean.FindAllBase;
import com.demo.application.bean.FindAllReportResBean;
import com.demo.application.bean.FindReportResBean;
import com.demo.application.entity.Report_Download;
import com.demo.application.entity.Users;
import com.demo.application.enums.FileType;
import com.demo.application.enums.ReportDownloadStatus;
import com.demo.application.enums.ReportType;
import com.demo.application.service.DownloadReportService;
import com.demo.application.service.UserService;

@RestController
@RequestMapping("/downloadReportController")
public class DownloadReportController {

	@Autowired
	private UserService userService;

	@Autowired
	private DownloadReportService downloadReportService;

	@PostMapping("/createTransactionReport")
	public CreateReportResBean createReport(@RequestBody CreateReportReqBean requestData)
			throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		Map<String, String> parameters = new HashMap<>();
		if (requestData.getFrom_date() != null && requestData.getTo_date() != null) {
			LocalDate fromDate = LocalDate.parse(requestData.getFrom_date());
			LocalDate toDate = LocalDate.parse(requestData.getTo_date());
			parameters.put(FindAllBase.Fields.from_date, fromDate.toString());
			parameters.put(FindAllBase.Fields.to_date, toDate.toString());
		} else {
			parameters.put(FindAllBase.Fields.from_date, "");
			parameters.put(FindAllBase.Fields.to_date, "");
		}

		Report_Download report_Download = new Report_Download();
		report_Download.setUser_id(requestData.getReq_user_id());
		report_Download.setReport_type(ReportType.TRANSACTION_MIS);
		report_Download.setStatus(ReportDownloadStatus.NOT_STARTED);
		report_Download.setFile_type(requestData.getFile_type() == null ? FileType.CSV : requestData.getFile_type());
		report_Download.setUrl("");
		report_Download.setParameters(parameters);

		Report_Download reportCreated = downloadReportService.createReport(report_Download);

		CreateReportResBean createReportRes = new CreateReportResBean();
		createReportRes.setMessage("Report Generated Successfully");
		return createReportRes;
	}

	@PostMapping("/findAllReport")
	public FindReportResBean findAllReport(@RequestBody CreateReportReqBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		List<Report_Download> lstReport = downloadReportService.findAlltheReports(requestData);

		List<FindAllReportResBean> lstFindAllReportBean = new ArrayList<>();
		FindReportResBean findReportResBean = new FindReportResBean();
		if (!CollectionUtils.isEmpty(lstReport)) {
			for (Report_Download rd : lstReport) {
				FindAllReportResBean findAllReportBean = new FindAllReportResBean();
				findAllReportBean.setUser_id(req_user_id);
				findAllReportBean.setErr_msg(rd.getErr_msg());
				findAllReportBean.setFile_name(rd.getFile_name());
				findAllReportBean.setFile_size(rd.getFile_size());
				findAllReportBean.setFile_type(rd.getFile_type());
				findAllReportBean.setReport_type(rd.getReport_type());
				findAllReportBean.setStatus(rd.getStatus());
				findAllReportBean.setUrl(rd.getUrl());
				lstFindAllReportBean.add(findAllReportBean);
			}
			findReportResBean.setFindAllReportResBean(lstFindAllReportBean);
			findReportResBean.setMessage("Data Fetched Successfully");
		} else {
			findReportResBean.setFindAllReportResBean(lstFindAllReportBean);
			findReportResBean.setMessage("Data not found");
		}

		return findReportResBean;
	}

	public Users validateUser(String userId) throws IllegalAccessException {

		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}
		return user;
	}
}
