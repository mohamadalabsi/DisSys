package com.me;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Date;

public interface DateServer extends Remote {
    String getName() throws RemoteException;
  //  void write(String data) throws RemoteException;
    Date getDate() throws RemoteException;
}
