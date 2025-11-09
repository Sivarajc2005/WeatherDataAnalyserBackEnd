package com.example.weather.Repository;

import com.example.weather.Model.WetherModel;
import com.example.weather.Model.YearlyData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface WeatherRepository extends JpaRepository<WetherModel, Long> {

    // FIX 1: Use standard JPQL functions (MONTH, YEAR, DAY)
    @Query("SELECT w FROM WetherModel w WHERE MONTH(w.datetimeutc) = :month AND YEAR(w.datetimeutc) = :year AND DAY(w.datetimeutc) = :day")
    List<WetherModel> getByDate(@Param("day") int day , @Param("month") int month , @Param("year") int year);

    // FIX 2: Use standard JPQL functions (MONTH, YEAR)
    @Query("SELECT w FROM WetherModel w WHERE MONTH(w.datetimeutc) = :month AND YEAR(w.datetimeutc) = :year")
    List<WetherModel> getByMonth(@Param("month") int month, @Param("year") int year);

    // FIX 3: Use Native SQL functions and the SQL table name 'wether_model'
    @Query(value = """
        SELECT
            MONTH(w.datetimeutc) AS month,
            MAX(w.temperature) AS maxTemp,
            MIN(w.temperature) AS minTemp,
            AVG(w.temperature) AS avgTemp
        FROM wether_model w
        WHERE YEAR(w.datetimeutc) = :year
        GROUP BY MONTH(w.datetimeutc)
        ORDER BY MONTH(w.datetimeutc)
    """ , nativeQuery = true)
    List<YearlyData> getYearlyAnalysis(@Param("year") int year);
}