import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap diem sinh vien :");
        int n = sc.nextInt();
        if (n <= 0){
            System.out.println("Loi so luong sinh vien khong hop le");
            return;
        }
        List<Double> score = new ArrayList<>();

        for (int i =0; i < n; i++){
            score.add(sc.nextDouble());
        }

        double max = score.get(0);
        double sum =0;
        int pass =0;
        int fail =0;

        for (double s : score){
            if (s > max){
                max = s;
            }
        }


        for (int i =0; i < score.size(); i++){
            for (int j =i+1; j< score.size(); j++){
                if (score.get(i) > score.get(j)){
                    double temp = score.get(i);
                    score.set(i, score.get(j));
                    score.set(j , temp);
                }
            }
        }


        for (double s : score){
            sum += s;
            if (s >= 5){
                pass++;
            }else {
                fail++;
            }
        }

        double avg = sum/n;
        System.out.println("Max score : " + max);
        System.out.println("sap xep danh sach theo thu tu tang dan:");
        for (double s : score){
            System.out.println(s + " ");
        }
        System.out.println("Average : " + avg);
        System.out.println("Pass : " + pass);
        System.out.println("Fail : " + fail);
    }

}
