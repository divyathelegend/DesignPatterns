package AdaptorPattern;

public class NewWeatherServiceAdaptor implements  WeatherService{

    NewWeatherService newWeatherService;

    public NewWeatherServiceAdaptor(NewWeatherService newWeatherService) {
        this.newWeatherService = newWeatherService;
    }


    @Override
    public String getWeatherData(String location) {
        return newWeatherService.fetchWeather();
    }
}
