package com.devsuperior.sendMailLoanBook.job;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SendBookLoanNotificationJobConfig {

	@Bean
	public Job sendBookLoanNotificationJob(Step sendEmailUserStep, JobRepository jobRepository) {
		return new JobBuilder("sendBookLoanNotificationJob", jobRepository)
				.start(sendEmailUserStep)
				.incrementer(new RunIdIncrementer())
				.build();
	}
}
