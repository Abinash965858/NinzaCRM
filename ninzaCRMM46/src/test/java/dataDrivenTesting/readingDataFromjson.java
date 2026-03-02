package dataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class readingDataFromjson {

	public static void main(String[] args) throws IOException, ParseException {

		FileReader reader=new FileReader("./src\\test\\resources\\Commondata.json");
		JSONParser jsonparser=new JSONParser();
		Object javaobject = jsonparser.parse(reader);//create object
		JSONObject obj=(JSONObject)javaobject;// object typecasting
		String value=obj.get("browser").toString();//return type convert to string
		System.out.println(value);
	}

}
