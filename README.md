# Portfolio demo

A static demo portfolio. All personal details are fictional.

## Preview
    npx wrangler dev

## Push to GitHub
Create an empty repository on GitHub, then run in this folder:

    git init
    git add .
    git commit -m "Portfolio demo"
    git branch -M main
    git remote add origin https://github.com/YOUR_USERNAME/portfolio-demo.git
    git push -u origin main

## Deploy on Cloudflare
In the dashboard open Workers & Pages, create an application, and import the repository.
Leave the build command empty. Deploy command: `npx wrangler deploy`.

## Java version (Spring Boot, needs Java 21)
    ./mvnw spring-boot:run     (Windows: .\mvnw.cmd spring-boot:run)

Open http://localhost:8080. Cloudflare serves only `public/`, so after changing the Java or templates, update `public/` too.
