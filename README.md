# 新闻管理台

基于 Spring Boot 2.7、Spring Data JPA、H2 的简单新闻增删改查应用，含中文管理界面和 REST API。`worker/` 提供 Cloudflare Workers Containers 入口，将请求转发到 Spring Boot 容器。

## 本地运行

需要 JDK 8+ 和 Maven 3.6+。

```sh
mvn spring-boot:run
```

浏览器访问 http://localhost:8080。默认使用本地 H2 文件数据库 `./data/newsdb`。

## API

- `GET /api/news?q=关键词`：新闻列表/搜索
- `GET /api/news/{id}`：查看单条
- `POST /api/news`：新增 JSON `{ "title": "...", "category": "...", "author": "...", "content": "..." }`
- `PUT /api/news/{id}`：更新
- `DELETE /api/news/{id}`：删除

## 部署到 Cloudflare

Cloudflare Workers Containers 需要 Workers 付费计划、Docker Desktop 正在运行，以及已登录的 Cloudflare 账号。

```sh
cd worker
npm install
npx wrangler login
npm run deploy
```

首次部署时按 Wrangler 提示创建 Container/Durable Object 资源。部署完成后，访问 Worker URL 即可使用管理界面。

> 当前样例使用 H2 文件数据库，适合演示和单实例试用。Cloudflare 容器重建/替换后，容器文件系统数据不适合作为持久化存储；正式使用请将数据库切换为托管 PostgreSQL（例如 Neon）或外置数据库，并配置相应连接环境变量。

## 部署到 Render

仓库根目录已包含 `render.yaml` 和 `Dockerfile`。将项目推送到 GitHub 后，在 Render 选择 **New → Blueprint** 并连接该仓库，Render 会读取 Blueprint 创建免费 Web Service。

免费服务空闲 15 分钟后会休眠，下一次访问可能需要等待启动；免费实例的本地文件不适合持久化保存新闻数据。正式使用请接入外部 PostgreSQL。
