package main;

public class Main {
	public static void main(String[] args) {
		class MyOwnThread extends Thread{
			@Override
			public void run() {
				for(int i = 0; i <=4; i++) {
					System.out.println("Thread-1 calışıyor: " + i);
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						System.err.println("Thread kesildi: " + e.getMessage());
					}
				}
				System.out.println("Thread-1 işi bitti.");
			}
		}
		
		MyOwnThread thread1 = new MyOwnThread();
		thread1.start();
		
		for(int i = 1; i <= 3; i++) {
			System.out.println("Main thread çalışıyor: " + i);
			try {
				Thread.sleep(1500);
			} catch (InterruptedException e) {
				System.err.println("Main thread kesildi: " + e.getMessage());
			}
		}
		
		System.out.println("Main thread işi bitti.");
	
	}
	
}

class RunnableExample{
	public static void main(String[] args) {
		System.out.println("Runnable örneği başlıyor...");
		
		class CounterTask implements Runnable {
			private String isim;
			private int limit;
			
			public CounterTask(String isim, int limit) {
				this.isim = isim;
				this.limit = limit;
			}
			
			@Override
			public void run() {
				for(int i= 1; i <= limit; i++) {
					System.out.println(isim + " sayıyor: " + i);
					try {
						Thread.sleep(500);
					} catch (InterruptedException e) {
						System.err.println(isim + " kesildi: " + e.getMessage());
					}
				}
			}
		}
		
		Thread thread1 = new Thread(new CounterTask("Thread-1", 5));
		Thread thread2 = new Thread(new CounterTask("Thread-2", 3));
		
		thread1.start();
		thread2.start();
		
		Thread lambaThread = new Thread(() ->{
			for(int i = 0; i <= 2; i++) {
				System.out.println("Lambda thread çalışıyor: " + i);
				try {
					Thread.sleep(700);
				} catch (InterruptedException e) {
					System.err.println("Lambda thread kesildi: " + e.getMessage());
				}
			}
		});
		lambaThread.start();
		
		System.out.println("Runnable örneği bitti. Tüm thread'ler çalışıyor...");
	}
}

class HomeWork {
	public static void main(String[] args) {
		Thread helloThread = new Thread(()->{
			for(int i = 0; i <= 2; i++) {
				System.out.println("Hello World! " + i);
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					System.err.println("Hello thread kesildi: " + e.getMessage());
					break;
				}
			}
		});		
		Thread byeThread = new Thread(() -> {
			for(int i = 0; i <= 2; i++) {
				System.out.println("Goodbye World! " + i);
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					System.err.println("Goodbye thread kesildi: " + e.getMessage());
					break;
				}
			}
		});
		helloThread.run();
		byeThread.start();
	}
}

class GuvenliOlmayanSayac {
	public int sayac = 0;
	
	public void artir() {
		sayac++;
	}
	
	public int getSayac() {
		return sayac;
	}
}
class RaceConditionExample {
	public static void main(String[] args) throws InterruptedException{
		GuvenliOlmayanSayac sayac = new GuvenliOlmayanSayac();
		
		Thread thread1 = new Thread(() ->{
			for(int i = 0; i < 1000; i++) {
				sayac.artir();
				System.out.println("Thread-1 sayacı artırdı: " + sayac.getSayac());
			}
			System.out.println("Thread-1 bitti");
		});
		
		Thread thread2 = new Thread(() -> {
			for(int i = 0; i < 1000; i++) {
				sayac.artir();
				System.out.println("Thread-2 sayacı artırdı: " + sayac.getSayac());
			}
			System.out.println("Thread-2 bitti");			
		});
        thread1.start();
        thread2.start();
        
        thread1.join();
        thread2.join();
	}
}

class GuvenliOlanSayac{
    private int sayac = 0;
    
    public synchronized void artir() {
        sayac++;
    }
    
    public synchronized int getSayac() {
        return sayac;
    }	
}
class SynchronizedExample{
	public static void main(String[] args) throws InterruptedException{
		GuvenliOlanSayac sayac = new GuvenliOlanSayac();

		Thread thread1 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				sayac.artir();
				System.out.println("Thread-1 sayacı artırdı: " + sayac.getSayac());
			}
			System.out.println("Thread-1 bitti");
		});

		Thread thread2 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				sayac.artir();
				System.out.println("Thread-2 sayacı artırdı: " + sayac.getSayac());
			}
			System.out.println("Thread-2 bitti");
		});
		thread1.start();
		thread2.start();
		
		thread1.join();
		thread2.join();
		System.out.println("Toplam sayaç değeri: " + sayac.getSayac());
	}
}

class BankaHesabi {
    private double bakiye = 100.0;
    
    public void paraYatir(double miktar) {
        synchronized(this) {
            System.out.println("Para yatırılıyor: " + miktar);
            bakiye += miktar;
            System.out.println("Yeni bakiye: " + bakiye);
        }
    }
    
    public void paraCek(double miktar) {
        synchronized(this) {
            System.out.println("Para çekiliyor: " + miktar);
            if (bakiye >= miktar) {
                bakiye -= miktar;
                System.out.println("Para çekildi. Yeni bakiye: " + bakiye);
            } else {
                System.out.println("Yetersiz bakiye! Mevcut: " + bakiye);
            }
        }
    }
    
    public synchronized double getBakiye() {
        return bakiye;
    }
}
class BankaOrnegi {
    public static void main(String[] args) throws InterruptedException {
        BankaHesabi hesap = new BankaHesabi();
        
        System.out.println("\n=== BANKA HESABİ ÖRNEĞİ ===");
        System.out.println("Başlangıç bakiye: " + hesap.getBakiye());

        Thread yatiran = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                hesap.paraYatir(50);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        
        Thread ceken = new Thread(() -> {
            for (int i = 1; i <= 4; i++) {
                hesap.paraCek(40);
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        
        yatiran.start();
        ceken.start();
        
        yatiran.join();
        ceken.join();
        
        System.out.println("Final bakiye: " + hesap.getBakiye());
    }
}


class OrtakDepo {
 private int veri;
 private boolean veriVar = false;
 public synchronized void veriUret(int deger) throws InterruptedException {
     while (veriVar) {
         System.out.println("Üretici bekliyor... (depo dolu)");
         wait();
     }
     
     veri = deger;
     veriVar = true;
     System.out.println("✓ Veri üretildi: " + deger);
     
     notify();
 }
 public synchronized int veriTuket() throws InterruptedException {
     while (!veriVar) {
         System.out.println("Tüketici bekliyor... (depo boş)");
         wait();
     }
     
     int deger = veri;
     veriVar = false;
     System.out.println("✗ Veri tüketildi: " + deger);
     
     notify(); 
     return deger;
 }
}
class ProducerConsumerOrnegi {
 public static void main(String[] args) {
     OrtakDepo depo = new OrtakDepo();
     
     System.out.println("=== PRODUCER-CONSUMER ÖRNEĞİ ===");
     
     Thread uretici = new Thread(() -> {
         try {
             for (int i = 1; i <= 5; i++) {
                 depo.veriUret(i * 10);
                 Thread.sleep(1000);
             }
             System.out.println("Üretici işini bitirdi!");
         } catch (InterruptedException e) {
             System.out.println("Üretici kesintiye uğradı!");
         }
     });
     
     Thread tuketici = new Thread(() -> {
         try {
             for (int i = 1; i <= 5; i++) {
                 int deger = depo.veriTuket();
                 Thread.sleep(1500);
             }
             System.out.println("Tüketici işini bitirdi!");
         } catch (InterruptedException e) {
             System.out.println("Tüketici kesintiye uğradı!");
         }
     });
     
     uretici.start();
     tuketici.start();
     
     try {
         Thread.sleep(8000);
         System.out.println("Ana thread bitiyor...");
     } catch (InterruptedException e) {
         e.printStackTrace();
     }
 }
}

class WaitVsSleepOrnegi {
 private static final Object kilit = new Object();
 public static void main(String[] args) {
     System.out.println("\n=== WAIT VS SLEEP FARKI ===");
     
     Thread thread1 = new Thread(() -> {
         synchronized(kilit) {
             System.out.println("Thread-1: Kilidi aldım");
             try {
                 System.out.println("Thread-1: wait() çağırıyorum (kilidi bırakıyorum)");
                 kilit.wait(3000); // Kilidi bırak, 3 saniye bekle
                 System.out.println("Thread-1: Uyandım, kilidi geri aldım");
             } catch (InterruptedException e) {
                 Thread.currentThread().interrupt();
             }
             System.out.println("Thread-1: İşim bitti");
         }
     });
     
     Thread thread2 = new Thread(() -> {
         try {
             Thread.sleep(1000); // 1 saniye bekle
             synchronized(kilit) {
                 System.out.println("Thread-2: Kilidi aldım");
                 System.out.println("Thread-2: notify() çağırıyorum");
                 kilit.notify(); // Thread-1'i uyandır
                 System.out.println("Thread-2: İşim bitti");
             }
         } catch (InterruptedException e) {
             Thread.currentThread().interrupt();
         }
     });
     
     thread1.start();
     thread2.start();
     
     try {
         thread1.join();
         thread2.join();
     } catch (InterruptedException e) {
         e.printStackTrace();
     }
 }
}

class ThreadStatesOrnegi {
 public static void main(String[] args) throws InterruptedException {
     System.out.println("\n=== THREAD STATES ÖRNEĞİ ===");
     
     Thread testThread = new Thread(() -> {
         try {
             System.out.println("Thread çalışmaya başladı");
             Thread.sleep(2000);
             System.out.println("Thread uyandı");
             
             for (int i = 0; i < 3; i++) {
                 System.out.println("İş yapıyor: " + i);
                 Thread.sleep(500);
             }
             
             System.out.println("Thread bitiyor");
         } catch (InterruptedException e) {
             System.out.println("Thread kesintiye uğradı");
         }
     });
     
     System.out.println("Durum: " + testThread.getState()); // NEW
     
     testThread.start();
     System.out.println("Durum: " + testThread.getState()); // RUNNABLE
     
     Thread.sleep(500);
     System.out.println("Durum: " + testThread.getState()); // TIMED_WAITING
     
     Thread.sleep(2000);
     System.out.println("Durum: " + testThread.getState()); // RUNNABLE
     
     System.out.println("Durum: " + testThread.getState()); // TERMINATED
 }
}









