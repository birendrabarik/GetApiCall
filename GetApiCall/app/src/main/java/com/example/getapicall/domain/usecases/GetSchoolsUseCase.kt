package com.example.getapicall.domain.usecases

import com.example.getapicall.domain.repository.NetworkRepository
import javax.inject.Inject

class GetSchoolsUseCase @Inject constructor(
private val networkRepository: NetworkRepository
){
suspend operator fun invoke() = networkRepository.getSchools()
}