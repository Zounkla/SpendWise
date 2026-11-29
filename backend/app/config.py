"""Application configuration loaded from environment variables."""

from pydantic_settings import BaseSettings, SettingsConfigDict


class Settings(BaseSettings):
    model_config = SettingsConfigDict(env_file=".env", extra="ignore")

    app_name: str = "SpendWise API"
    environment: str = "dev"
    database_url: str = "postgresql+psycopg://spendwise:spendwise@localhost:5432/spendwise"
    openai_api_key: str = ""


settings = Settings()