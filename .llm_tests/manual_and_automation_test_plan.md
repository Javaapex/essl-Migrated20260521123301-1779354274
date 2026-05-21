**Test Plan for Migrated Java Project**

**Unit Test Inventory:**

1. `ProjectApplication`:
	* `main` method: assert that application starts successfully
2. `AttendanceController`:
	* `buildSummary` method: assert that summary string is correctly formatted
	* `sendAttendanceEmailHtml` method: assert that email is sent successfully
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert that email is sent successfully

**Automated Test Plan:**

1. Integration Tests:
	* Test SOAP client functionality
	* Test email service functionality
	* Test attendance service functionality
2. API Checks:
	* Test attendance API endpoints (e.g. GET /api/attendance, POST /api/attendance)
3. Regression Suite:
	* Test attendance report generation
	* Test daily attendance email sending
	* Test weekly attendance report generation

**Manual Test Cases:**

1. Top User Flows:
	* Test attendance report generation
		+ Steps: Log in, navigate to attendance report page, select date range, generate report
		+ Expected Result: Report is generated successfully
	* Test daily attendance email sending
		+ Steps: Log in, navigate to attendance report page, select date range, send email
		+ Expected Result: Email is sent successfully
	* Test weekly attendance report generation
		+ Steps: Log in, navigate to attendance report page, select date range, generate report
		+ Expected Result: Report is generated successfully

**Version-Migration Focus:**

1. Tests likely to break due to dependency/runtime version changes:
	* SOAP client functionality (due to changes in SOAP protocol or client library)
	* Email service functionality (due to changes in email provider or library)
	* Attendance service functionality (due to changes in database schema or library)
	* Cron job functionality (due to changes in scheduling library or runtime environment)