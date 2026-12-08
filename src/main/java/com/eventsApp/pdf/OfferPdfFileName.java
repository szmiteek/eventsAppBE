package com.eventsApp.pdf;

import com.eventsApp.offer.model.Offer;

import java.time.format.DateTimeFormatter;

/**
 * The name under which the client and the tenant get the offer PDF: "client_dd.MM.yyyy.pdf".
 * Only the downloaded or attached file is named like this — on disk it is still stored by offer id,
 * so a corrected name or date doesn't lose the generated file.
 */
public final class OfferPdfFileName {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    /** Characters Windows or macOS refuse in a file name; the client types the name freely. */
    private static final String FORBIDDEN = "[\\\\/:*?\"<>|\\p{Cntrl}]";
    private static final int MAX_CLIENT_LENGTH = 100;

    private OfferPdfFileName() {
    }

    public static String of(Offer offer) {
        String client = offer.getPersonalData() == null ? "" : offer.getPersonalData()
                .replaceAll(FORBIDDEN, " ")
                .replaceAll("\\s+", " ")
                .strip()
                // A leading dot would make the downloaded file hidden.
                .replaceFirst("^\\.+", "");
        if (client.length() > MAX_CLIENT_LENGTH) {
            client = client.substring(0, MAX_CLIENT_LENGTH).strip();
        }
        if (client.isEmpty()) {
            client = "oferta-" + offer.getId();
        }
        String date = offer.getEventDate() == null ? "" : "_" + offer.getEventDate().format(DATE);
        return client + date + ".pdf";
    }
}
