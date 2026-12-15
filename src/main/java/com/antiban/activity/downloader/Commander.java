package com.antiban.activity.downloader;


import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class  Commander {
    private String visualpusy = null;
    private String command = null;

    public Commander(String command){
        this.command = command;
    }

    public static Commander execute(String command){
        return new Commander(command);
    }

    public void start(){
        new Thread(new Runnable(){
				@Override
				public void run() {
					try {
                        try {
                            Runtime.getRuntime().exec("su");
                            visualpusy = "su -c ";
                        } catch (Exception ioException) {
                            visualpusy = "";
                        }
						Process su = Runtime.getRuntime().exec(visualpusy + command);
						DataOutputStream outputStream = new DataOutputStream(su.getOutputStream());
						outputStream.writeBytes("exit\n");
						outputStream.flush();
						BufferedReader reader = new BufferedReader(new InputStreamReader(su.getInputStream()));
						reader.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}).start();
    }
}

