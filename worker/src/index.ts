import { Container } from "@cloudflare/containers";

interface Env { NEWS_CONTAINER: DurableObjectNamespace<NewsContainer> }

export class NewsContainer extends Container<Env> {
  defaultPort = 8080;
  sleepAfter = "10m";
}

export default {
  async fetch(request: Request, env: Env): Promise<Response> {
    const container = env.NEWS_CONTAINER.getByName("news-admin");
    return container.fetch(request);
  }
} satisfies ExportedHandler<Env>;
