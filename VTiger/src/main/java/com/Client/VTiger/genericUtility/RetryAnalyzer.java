package com.Client.VTiger.genericUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer
{

	int start=1;
	int limit=5;
	@Override
	public boolean retry(ITestResult result) 
	{
		if(start<=limit) {
			start++;
			return true;
		}else {
			return false;
		}
	}

}
