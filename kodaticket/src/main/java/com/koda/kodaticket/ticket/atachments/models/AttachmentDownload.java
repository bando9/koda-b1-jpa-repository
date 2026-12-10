package com.koda.kodaticket.ticket.atachments.models;

import org.springframework.core.io.Resource;

public record AttachmentDownload(
        TicketAttachment metadata,
        Resource resource) {

}
