package com.example.myweather;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class WeatherService {

    public interface WeatherCallback {
        void onSuccess(WeatherData weatherData);
        void onError(String error);
    }

    private final Map<String, WeatherData> cityWeatherData = new HashMap<>();

    public WeatherService() {
        initFakeWeatherData();
    }

    // Dữ liệu thời tiết cố định cho từng thành phố
    private void initFakeWeatherData() {
        cityWeatherData.put("Hanoi", createWeather("Hanoi", "VN", 28.5, "Trời nắng nhẹ ☀️"));
        cityWeatherData.put("Ho Chi Minh City", createWeather("Ho Chi Minh City", "VN", 32.0, "Trời nắng nóng 🌤️"));
        cityWeatherData.put("Da Nang", createWeather("Da Nang", "VN", 30.0, "Trời có mây 🌥️"));
        cityWeatherData.put("Hai Phong", createWeather("Hai Phong", "VN", 27.0, "Có sương mù 🌫️"));
        cityWeatherData.put("Can Tho", createWeather("Can Tho", "VN", 31.0, "Trời oi bức ☀️"));
        cityWeatherData.put("Nha Trang", createWeather("Nha Trang", "VN", 29.0, "Trời nắng đẹp ☀️"));
        cityWeatherData.put("Hue", createWeather("Hue", "VN", 26.5, "Trời âm u ☁️"));
        cityWeatherData.put("Vung Tau", createWeather("Vung Tau", "VN", 30.5, "Có gió biển 🌊"));
        cityWeatherData.put("Da Lat", createWeather("Da Lat", "VN", 20.0, "Trời mát mẻ 🌿"));
        cityWeatherData.put("Phu Quoc", createWeather("Phu Quoc", "VN", 31.0, "Trời nắng 🌴"));

        cityWeatherData.put("Tokyo", createWeather("Tokyo", "JP", 22.0, "Có mưa nhỏ 🌧️"));
        cityWeatherData.put("Seoul", createWeather("Seoul", "KR", 18.0, "Trời lạnh 🌬️"));
        cityWeatherData.put("Bangkok", createWeather("Bangkok", "TH", 33.0, "Trời oi nóng ☀️"));
        cityWeatherData.put("Singapore", createWeather("Singapore", "SG", 31.5, "Ẩm ướt và nóng 🌦️"));
        cityWeatherData.put("London", createWeather("London", "UK", 15.0, "Có mưa phùn 🌧️"));
        cityWeatherData.put("Paris", createWeather("Paris", "FR", 17.0, "Nhiều mây ☁️"));
        cityWeatherData.put("New York", createWeather("New York", "US", 12.0, "Gió lạnh 🌬️"));
        cityWeatherData.put("Los Angeles", createWeather("Los Angeles", "US", 25.0, "Trời nắng ấm 🌤️"));
        cityWeatherData.put("Sydney", createWeather("Sydney", "AU", 20.0, "Mát mẻ 🌤️"));
        cityWeatherData.put("Dubai", createWeather("Dubai", "AE", 38.0, "Nắng nóng gay gắt 🔥"));
    }

    private WeatherData createWeather(String city, String country, double temp, String desc) {
        Random random = new Random();
        WeatherData data = new WeatherData();
        data.setCityName(city);
        data.setCountry(country);
        data.setTemperature(temp);
        data.setFeelsLike(temp - 0.5 + random.nextDouble());
        data.setMinTemp(temp - 2);
        data.setMaxTemp(temp + 2);
        data.setHumidity(60 + random.nextInt(20));
        data.setPressure(1000 + random.nextInt(30));
        data.setWindSpeed(1 + random.nextDouble() * 3);
        data.setWindDeg(random.nextInt(360));
        data.setDescription(desc);
        data.setWeatherMain(desc);
        data.setVisibility(10000);
        data.setClouds(random.nextInt(50));
        data.setSunrise(System.currentTimeMillis() / 1000 - 21600);
        data.setSunset(System.currentTimeMillis() / 1000 + 21600);
        return data;
    }

    public void getWeatherByCity(String city, WeatherCallback callback) {
        new Thread(() -> {
            try {
                Thread.sleep(700); // giả lập thời gian tải
                WeatherData data = cityWeatherData.get(city);
                if (data != null) {
                    callback.onSuccess(data);
                } else {
                    callback.onError("Không có dữ liệu cho thành phố này");
                }
            } catch (Exception e) {
                callback.onError("Lỗi xử lý: " + e.getMessage());
            }
        }).start();
    }
}
