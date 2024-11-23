package team13.fft.datastore;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import team13.fft.model.Buyer;
import team13.fft.model.Category;

//Author: Sam Kyataka
@SuppressWarnings("unused")
public class ObjectReader<ObjType> implements DataReader<ObjType>{
	private String fileName;
	private ArrayList<ObjType> list;
	
	public ObjectReader (String fileIn) {
		fileName = fileIn;
		list = null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public ArrayList<ObjType> load() {
		list = new ArrayList<ObjType>();
		boolean doneReading = false;
		FileInputStream inputStream = null;
		ObjectInputStream objStream = null;
		
		try {
			inputStream = new FileInputStream(fileName);
			objStream = new ObjectInputStream(inputStream);
			boolean end = false;
			while(!end) {
				try {
					list.add((ObjType) objStream.readObject());
				}
				catch(EOFException e) {
					end = true;
				}
			}
			doneReading = true;
		}
		catch(ClassNotFoundException e) {
			System.out.println("Failed in reading the whole file\n");
			e.printStackTrace();
		}
		catch(IOException e) {
			System.out.println("Failed opening the input streams\n");
			e.printStackTrace();
		}
		finally {
			if(inputStream != null) {
				try {
					if (objStream != null) {
						objStream.close();
					}					
					inputStream.close();
				} catch (IOException e) {
					System.out.println("Failed in closing the input streams\n");
					e.printStackTrace();
				}
			}
		}
		
		if (!doneReading) {
			return null;
		}	
		return list;
	}
}
