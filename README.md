# Blog Web Sitesi

Bu proje, kullanıcıların blog içerikleri oluşturup paylaşmasına olanak sağlayan full stack bir web sitesidir. Backend kısmı **Spring Boot**, frontend kısmı ise **React** kullanılarak geliştirilmiştir. Bu proje, **Spring Boot öğrenim aşamasında geliştirilmiş bir giriş/deneme projesidir**.

## Özellikler

- Kullanıcı kaydı ve giriş (authentication)
- Blog yazısı oluşturma, düzenleme ve silme
- REST API ile frontend-backend entegrasyonu
- Responsive tasarım

## Teknolojiler

- **Backend:** JDK 25, Spring Boot, Spring Security Spring, Data JPA, H2 Database, Lombok
- **Frontend:** NodeJS, React, Axios, React Router, Quill

- **Araçlar:** Maven, NPM

## Kurulum & Uygulamayı çalıştırma

1. Repo klonla:
	1. `git clone https://github.com/rbaykan/BlogSite.git`
2. Spring Boot uygulamasını çalıştır
	1. Proje içindeki `Springboot` klasörüne geç `cd springboot`
	2. Bağımlılıkları yükle `mvn install`
	3. Uygulamayı çalıştır `mvn spring-boot:run`
3. React uygulamasını çalıştır
	1. Proje içindeki `React` klasörüne geç `cd React`
	2. Bağımlılıkları yükle `npm install`
	3. Uygulamayı çalıştır `npm run dev`
4. Uygulamaya geçiş
	1. Tarayıcıdan http://localhost:5173 adresine girerek uygulamaya erişebilirsin.
