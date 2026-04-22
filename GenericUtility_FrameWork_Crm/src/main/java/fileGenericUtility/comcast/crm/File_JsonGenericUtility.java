package fileGenericUtility.comcast.crm;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class File_JsonGenericUtility 
{
	public String getDataFromJsonFile(String key) throws Exception
	{
		FileReader fileR= new FileReader("./configAppdata_GenericUtility/appCommonData.json");
		
		JSONParser parser= new JSONParser();
		
		Object obj = parser.parse(fileR);
		
			//step2:convert java object into json object using down casting
		
			JSONObject map = (JSONObject)obj;
			String data =(String) map.get(key);
				
			//get the value from json file using key
			System.out.println(map.get("url"));
			return data;
	}

}
