@echo off
set RESULTS=target\allure-results
set REPORT=allure-report

if exist %REPORT%\history (
    xcopy %REPORT%\history %RESULTS%\history /E /I /Y >nul
)

call allure generate %RESULTS% --clean -o %REPORT%
call allure open %REPORT%