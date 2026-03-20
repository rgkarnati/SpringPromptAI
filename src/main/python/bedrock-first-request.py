from openai import OpenAI
import os
import httpx

# Get the presigned URL from environment or use the one from application.properties
api_key = os.getenv('OPENAI_API_KEY', 'bedrock-api-key-')
# Create HTTP client with SSL verification disabled
http_client = httpx.Client(verify=False)

# Create OpenAI client pointing to Bedrock Mantle endpoint
client = OpenAI(
    api_key=api_key,
    base_url="https://bedrock-mantle.us-west-2.api.aws/v1",
    http_client=http_client
)

# Make a request to Bedrock model via OpenAI SDK
try:
    print("api_key:")
    print(api_key)
    response = client.chat.completions.create(
        model="openai.gpt-oss-120b",
        messages=[
            {"role": "user", "content": "What is today's date?"}
        ],
        max_tokens=1024
    )
    print("Response:")
    print(response.choices[0].message.content)
except Exception as e:
    print(f"Error: {type(e).__name__}: {str(e)}")
