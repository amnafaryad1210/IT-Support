package cui.login.donot;


import java.io.*;
import java.util.ArrayList;

public class FileManager  {
    public static void saveRequest(ServiceRequest request)throws IOException {
        BufferedWriter bW=new BufferedWriter(new FileWriter("data-request.txt",true));
        bW.write(request.toFileLine());
        bW.newLine();
        bW.close();

    }

    public static ArrayList<ServiceRequest> loadRequests() throws IOException{
        ArrayList<ServiceRequest> list = new ArrayList<>();
        File file=new File("data-request.txt");

        if(!file.exists()){
            return list;
        }
        BufferedReader br =new BufferedReader(new FileReader(file));
        String line;
        while((line = br.readLine())!=null){
            String [] data= line.split(",");
            String name=data[1];
            String room=data[2];
            String contact=data[3];
            String type=data[4];
            String priority=data[5];
            int hour =Integer.parseInt(data[6]);
            boolean followUp=Boolean.parseBoolean(data[8]);
            boolean parts=Boolean.parseBoolean(data[9]);

            ServiceRequest request;
            if(type.equals("IT Support"))
            {
                request = new ITSupportRequest(name, room, contact, priority, hour,followUp, parts);
            }
            else
            {
                request = new MaintenanceRequest(name, room, contact, priority, hour ,followUp, parts);

            }
            list.add(request);

        }
        br.close();
        return list;
    }

   /* public static void exportSummary(ArrayList<ServiceRequest> list) throws IOException{

        BufferedWriter bw = new BufferedWriter(new FileWriter("request_summary.txt"));

        double totalFee=0;

        for (ServiceRequest r: list){
            totalFee += r.calculateFee();
        }
        bw.write("Total Requests:"+list.size());
        bw.newLine();
        bw.write("Total Estimate Fee" + totalFee);
        bw.close();
    }*/
}
