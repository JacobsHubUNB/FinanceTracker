package team13.fft.datastore;

import java.util.ArrayList;

public interface DataReader<ObjType> {
	public abstract ArrayList<ObjType> load();
}
