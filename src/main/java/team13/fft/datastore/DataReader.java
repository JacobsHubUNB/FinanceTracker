package team13.fft.datastore;

import java.util.ArrayList;
//Author: Sam Kyataka
public interface DataReader<E> {
	public abstract ArrayList<E> load();
}
