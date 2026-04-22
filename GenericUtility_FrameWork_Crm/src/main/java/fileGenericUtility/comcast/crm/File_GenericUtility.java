package fileGenericUtility.comcast.crm;

import java.io.FileInputStream;
import java.util.Properties;

public class File_GenericUtility 
{
	public String getdataFromPropertiesFile(String key) throws Exception
	{
		FileInputStream fis= new FileInputStream("./configAppdata_GenericUtility/commondata.properties");
		Properties pObj= new Properties();
		pObj.load(fis);
		
		String data = pObj.getProperty(key);
		
		return data;
	}

}
