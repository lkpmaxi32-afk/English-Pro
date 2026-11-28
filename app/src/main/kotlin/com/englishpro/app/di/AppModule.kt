package com.englishpro.app.di

import android.content.Context
import com.englishpro.app.services.PronunciationCheckerService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun providePronunciationCheckerService(): PronunciationCheckerService {
        return PronunciationCheckerService()
    }

    @Singleton
    @Provides
    fun provideApplicationContext(
        @ApplicationContext context: Context
    ): Context = context
}
