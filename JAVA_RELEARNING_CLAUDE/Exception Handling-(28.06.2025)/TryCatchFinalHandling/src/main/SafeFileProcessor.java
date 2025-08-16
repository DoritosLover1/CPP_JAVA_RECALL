package main;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Custom Exception sınıfı
class InvalidFileFormatException extends Exception {
    public InvalidFileFormatException(String message) {
        super(message);
    }
    
    public InvalidFileFormatException(String message, Throwable cause) {
        super(message, cause);
    }
}

// Log sistemi için basit logger
class FileLogger {
    private static final String LOG_FILE = "error_log.txt";
    
    public static void logError(String message, Exception e) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logEntry = String.format("[%s] ERROR: %s - %s%n", timestamp, message, e.getMessage());
        
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(logEntry);
            System.out.println("Hata log dosyasına kaydedildi: " + logEntry.trim());
        } catch (IOException logException) {
            System.err.println("Log yazma hatası: " + logException.getMessage());
        }
    }
    
    public static void logInfo(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logEntry = String.format("[%s] INFO: %s%n", timestamp, message);
        System.out.println(logEntry.trim());
    }
}

public class SafeFileProcessor {
    
    // Dosya okuma metodu - try-with-resources kullanarak
    public List<String> readFile(String filename) throws FileNotFoundException, IOException {
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line.trim());
            }
            
            // Dosya boş mu kontrol et
            if (lines.isEmpty()) {
                FileLogger.logInfo("Uyarı: Dosya boş - " + filename);
                System.out.println("⚠️  Dosya boş: " + filename);
            } else {
                FileLogger.logInfo("Dosya başarıyla okundu: " + filename + " (" + lines.size() + " satır)");
            }
            
        } catch (FileNotFoundException e) {
            FileLogger.logError("Dosya bulunamadı", e);
            throw e; // Exception'ı tekrar fırlat
        } catch (IOException e) {
            FileLogger.logError("Dosya okuma hatası", e);
            throw e;
        }
        
        return lines;
    }
    
    // Dosya yazma metodu
    public void writeFile(String filename, List<String> content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String line : content) {
                writer.write(line);
                writer.newLine();
            }
            FileLogger.logInfo("Dosya başarıyla yazıldı: " + filename + " (" + content.size() + " satır)");
        } catch (IOException e) {
            FileLogger.logError("Dosya yazma hatası", e);
            throw e;
        }
    }
    
    // Dosya formatını kontrol et (Custom Exception kullanımı)
    public void validateFileFormat(String filename) throws InvalidFileFormatException {
        if (!filename.toLowerCase().endsWith(".txt")) {
            throw new InvalidFileFormatException("Sadece .txt dosyaları desteklenir: " + filename);
        }
        
        // Dosya adında özel karakterler var mı kontrol et
        if (filename.contains("*") || filename.contains("?") || filename.contains("<") || filename.contains(">")) {
            throw new InvalidFileFormatException("Dosya adında geçersiz karakterler: " + filename);
        }
    }
    
    // Çoklu exception handling örneği
    public void processMultipleFiles(String[] filenames) {
        int successCount = 0;
        int errorCount = 0;
        
        for (String filename : filenames) {
            try {
                // Format kontrolü
                validateFileFormat(filename);
                
                // Dosyayı oku
                List<String> lines = readFile(filename);
                
                // İşlem yap (örnek: satır sayısını yazdır)
                System.out.println("✅ " + filename + " -> " + lines.size() + " satır okundu");
                successCount++;
                
            } catch (InvalidFileFormatException e) {
                System.err.println("❌ Format hatası: " + e.getMessage());
                FileLogger.logError("Format hatası", e);
                errorCount++;
                
            } catch (FileNotFoundException e) {
                System.err.println("❌ Dosya bulunamadı: " + filename);
                errorCount++;
                
            } catch (IOException e) {
                System.err.println("❌ IO hatası: " + filename + " - " + e.getMessage());
                errorCount++;
                
            } catch (Exception e) {
                // Beklenmeyen hatalar için genel catch
                System.err.println("❌ Beklenmeyen hata: " + filename + " - " + e.getMessage());
                FileLogger.logError("Beklenmeyen hata", e);
                errorCount++;
            }
        }
        
        // Özet rapor
        System.out.println("\n📊 İşlem Özeti:");
        System.out.println("Başarılı: " + successCount);
        System.out.println("Hatalı: " + errorCount);
        System.out.println("Toplam: " + (successCount + errorCount));
    }
    
    // Exception chaining örneği
    public void processFileWithChaining(String filename) throws Exception {
        try {
            validateFileFormat(filename);
            List<String> lines = readFile(filename);
            
            // Dosya içeriğini analiz et
            if (lines.size() > 1000) {
                throw new RuntimeException("Dosya çok büyük: " + lines.size() + " satır");
            }
            
        } catch (InvalidFileFormatException e) {
            // Original exception'ı wrap et
            throw new Exception("Dosya işleme hatası: " + filename, e);
        } catch (IOException e) {
            throw new Exception("Dosya erişim hatası: " + filename, e);
        }
    }
    
    // Main metod - test için
    public static void main(String[] args) {
        SafeFileProcessor processor = new SafeFileProcessor();
        
        // Test dosyaları (bazıları mevcut olmayabilir)
        String[] testFiles = {
            "test1.txt",
            "test2.txt", 
            "invalid.pdf",  // Format hatası
            "nonexistent.txt"  // Dosya yok
        };
        
        System.out.println("🚀 Güvenli Dosya İşlemci Testi Başlıyor...\n");
        
        // Test 1: Çoklu dosya işleme
        processor.processMultipleFiles(testFiles);
        
        System.out.println("\n" + "=".repeat(50));
        
        // Test 2: Exception chaining
        try {
            processor.processFileWithChaining("huge_file.txt");
        } catch (Exception e) {
            System.out.println("🔗 Exception Chain:");
            System.out.println("Ana hata: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Asıl sebep: " + e.getCause().getClass().getSimpleName() + " - " + e.getCause().getMessage());
            }
        }
        
        // Test 3: Dosya yazma
        try {
            List<String> sampleData = Arrays.asList(
                "Bu bir test dosyasıdır",
                "Exception handling örnekleri",
                "Java ile güvenli dosya işlemleri"
            );
            
            processor.writeFile("output_test.txt", sampleData);
            System.out.println("✅ Test dosyası oluşturuldu: output_test.txt");
            
        } catch (IOException e) {
            System.err.println("❌ Test dosyası oluşturulamadı: " + e.getMessage());
        }
        
        System.out.println("\n📝 Detaylı loglar 'error_log.txt' dosyasında!");
    }
}
