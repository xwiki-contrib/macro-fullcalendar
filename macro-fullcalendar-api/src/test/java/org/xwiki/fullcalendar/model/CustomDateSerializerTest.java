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

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link CustomDateSerializer}.
 *
 * @version $Id$
 */
class CustomDateSerializerTest
{
    @Test
    void serialize() throws Exception
    {
        ObjectMapper mapper = new ObjectMapper()
            .registerModule(new SimpleModule().addSerializer(Date.class, new CustomDateSerializer()));
        LocalDateTime localDate = LocalDateTime.of(2026, 12, 1, 10, 15, 42, 7_000_000);
        Date date = Date.from(localDate.atZone(ZoneId.systemDefault()).toInstant());

        assertEquals("\"2026-12-01T10:15:42.007\"", mapper.writeValueAsString(date));
    }
}
