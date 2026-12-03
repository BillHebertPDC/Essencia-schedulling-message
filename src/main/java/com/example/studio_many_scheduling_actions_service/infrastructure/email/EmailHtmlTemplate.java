package com.example.studio_many_scheduling_actions_service.infrastructure.email;

import org.springframework.web.util.HtmlUtils;

public final class EmailHtmlTemplate {

    private EmailHtmlTemplate() {
    }

    public static String envolver(String assunto, String corpo) {
        String conteudo = HtmlUtils.htmlEscape(corpo == null ? "" : corpo)
                .replace("\n", "<br>");

        return """
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                  <meta charset="UTF-8">
                  <meta name="viewport" content="width=device-width, initial-scale=1.0">
                  <title>%s</title>
                </head>
                <body style="margin:0;padding:0;background-color:#f6f1ea;">
                  <table role="presentation" width="100%%" cellpadding="0" cellspacing="0"
                         style="background-color:#f6f1ea;padding:32px 16px;">
                    <tr>
                      <td align="center">
                        <table role="presentation" width="600" cellpadding="0" cellspacing="0"
                               style="max-width:600px;width:100%%;background-color:#ffffff;
                                      border-radius:16px;overflow:hidden;
                                      box-shadow:0 4px 20px rgba(0,0,0,0.06);">
                          <tr>
                            <td style="background-color:#3d2b1f;padding:28px 32px;text-align:center;">
                              <span style="font-family:Georgia,'Times New Roman',serif;
                                           font-size:26px;letter-spacing:4px;color:#d4af37;">
                                STUDIO ESSÊNCIA
                              </span>
                            </td>
                          </tr>
                          <tr>
                            <td style="height:4px;background-color:#d4af37;font-size:0;line-height:0;">&nbsp;</td>
                          </tr>
                          <tr>
                            <td style="padding:32px;font-family:Arial,Helvetica,sans-serif;
                                       font-size:15px;line-height:1.7;color:#3a322c;">
                              <div style="font-family:Arial,Helvetica,sans-serif;
                                          font-size:15px;line-height:1.7;color:#3a322c;">
                                %s
                              </div>
                            </td>
                          </tr>
                          <tr>
                            <td style="padding:20px 32px 28px;text-align:center;
                                       font-family:Arial,Helvetica,sans-serif;font-size:12px;
                                       color:#9a8f85;border-top:1px solid #efe8df;">
                              Studio Essência &middot; Cuide de você<br>
                              Este é um e-mail automático, não responda.
                            </td>
                          </tr>
                        </table>
                      </td>
                    </tr>
                  </table>
                </body>
                </html>
                """.formatted(
                HtmlUtils.htmlEscape(assunto == null ? "" : assunto),
                conteudo);
    }
}
