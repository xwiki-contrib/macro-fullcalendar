/*
 * See the NOTICE file distributed with this work for additional
 * information regarding copyright ownership.
 *
 * This is free software; you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as
 * published by the Free Software Foundation; either version 2.1 of
 * the License, or (at your option) any later version.
 *
 * This software is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this software; if not, write to the Free
 * Software Foundation, Inc., 51 Franklin St, Fifth Floor, Boston, MA
 * 02110-1301 USA, or see the FSF site: http://www.fsf.org.
 */
package org.xwiki.fullcalendar.model;

import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.xwiki.stability.Unstable;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

/**
 * Custom serializer for {@link Date} objects. Uses a {@link DateTimeFormatter} to format the object into a string
 * with the pattern: "yyyy-MM-dd'T'HH:mm:ss.SSS".
 *
 * @version $Id$
 * @since 2.4.3
 */
@Unstable
public class CustomDateSerializer extends JsonSerializer<Date>
{
    // The serializer instance is shared between threads, so the formatter has to be thread-safe.
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");

    @Override
    public void serialize(Date value, JsonGenerator gen, SerializerProvider serializers) throws IOException
    {
        gen.writeString(value != null
            ? FORMATTER.format(Instant.ofEpochMilli(value.getTime()).atZone(ZoneId.systemDefault())) : null);
    }
}
