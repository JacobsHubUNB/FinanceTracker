package team13.fft.datastore;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

import team13.fft.model.ObjectList;

//Author: Sam Kyataka
public class ObjectWriter <ObjType extends Serializable , ListType extends ObjectList<ObjType>> implements DataWriter{
	private String fileName;
	private ListType list;
	
	public ObjectWriter(String fileIn, ListType listIn) {
		fileName = fileIn;
		list = listIn;
	}
	
	@Override
	public boolean upload() {
		boolean success = false;
		if(list != null) {
			FileOutputStream outStream = null;
			ObjectOutputStream objStream = null;
			try {
				outStream = new FileOutputStream(fileName);
				objStream = new ObjectOutputStream(outStream);
				ArrayList<ObjType> data = list.getList();
				for (int i = 0; i < data.size(); i++) {
					objStream.writeObject(data.get(i));
				}				
				success = true;				
			}
			catch(IOException e) {
				System.out.println("Writing Objects to the file failed");
			}
			finally {
				if (outStream != null && objStream != null) {
					try{
						objStream.close();
						outStream.close();
					}
					catch (IOException e) {
						System.out.println("Failed closing the object output streams.");
					}									
				}
			}
		}
		return success;
	}

}
