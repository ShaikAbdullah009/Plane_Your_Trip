package com.tours.repos;

import com.tours.models.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourPackageRepository extends JpaRepository<TourPackage,Long> {
    TourPackage findByPkgName(String pkgName);
}
