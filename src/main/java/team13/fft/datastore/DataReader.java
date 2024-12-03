package team13.fft.datastore;

import java.util.ArrayList;
//Author: Sam Kyataka
public interface DataReader<ObjType> {
	public abstract ArrayList<ObjType> load();
	public abstract void setFileName(String fileName);
}
