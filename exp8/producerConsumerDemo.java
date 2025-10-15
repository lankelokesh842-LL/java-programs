import java.io.*;
class producer extends Thread
{
StringBuffer sb;
producer()
{
sb=new StringBuffer();
}
public void run()
{
synchronized(sb)
{
for(int i=0;i<10;i++)
{
try
{
sb.append(i+":");
Thread.sleep(100);
System.out.println("appending");
}
catch(Exception e)
{
}
}
sb.notify();
}
}
}
class Consumer extends Thread
{
producer prob;
Consumer(producer prob)
{
this.prob=prob;
}
public void run()
{
synchronized(prob.sb)
{
try
{
prob.sb.wait();
}
catch(Exception e)
{
}
}
System.out.println(prob.sb);
}
}
public class producerConsumerDemo
{
public static void main(String[] args)
{
producer obj1=new producer();
Consumer obj2=new Consumer(obj1);
Thread t1=new Thread(obj1);
Thread t2=new Thread(obj2);
t2.start();
t1.start();
}
}