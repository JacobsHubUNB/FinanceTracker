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
	}

	@SuppressWarnings("unchecked")
	@Override
	public ArrayList<ObjType> load() {
		list = new ArrayList<ObjType>();
		FileInputStream inputStream = null;
		
		try {
			inputStream = new FileInputStream(fileName);
			ObjectInputStream objStream = new ObjectInputStream(inputStream);
			boolean end = false;
			while(!end) {
				try {
					list.add((ObjType) objStream.readObject());
				}
				catch(EOFException e) {
					end = true;
				}
			}
			objStream.close();		
		}
		catch(IOException | ClassNotFoundException e) {
			System.out.println("Failed in reading the whole file\n");
			e.printStackTrace();
		}
		finally {
			if(inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException e) {
					System.out.println("Failed in closing input stream\n");
					e.printStackTrace();
				}
			}
		}
		return list;
	}
}
