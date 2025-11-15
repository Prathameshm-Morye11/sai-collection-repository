package com.demo.application.service;

import java.util.List;

import com.demo.application.bean.CreateReportReqBean;
import com.demo.application.entity.Report_Download;

public interface DownloadReportService {

	public Report_Download createReport(Report_Download report_Download);

	public List<Report_Download> findAlltheReports(CreateReportReqBean request_data);

	public List<Report_Download> findAlltheReportsByStatus(CreateReportReqBean request_data);
}
