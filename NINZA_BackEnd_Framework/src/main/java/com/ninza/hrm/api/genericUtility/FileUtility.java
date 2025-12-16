package com.ninza.hrm.api.genericUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility 
{
public String getDataFromPropertyFile(String key)
{
	String data=null;
	try {
		FileInputStream fis=new FileInputStream("./config_env_data/configEnvData.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		data=pobj.getProperty(key);
		}
		catch (Exception e) {
		}
	return data;
}

}
