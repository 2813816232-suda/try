package org.example;

public class Main {
    public static void main(String[] args) {
        try {
            // try内部必须放入会抛出InterruptedException的sleep代码
            System.out.println("倒计时开始！");
            for (int t = 5; t >= 1; t--) {
                System.out.println(t + " 秒");
                Thread.sleep(1000); // 这行代码会抛出中断异常，匹配下方catch
            }
            System.out.println("倒计时结束！程序启动成功");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}