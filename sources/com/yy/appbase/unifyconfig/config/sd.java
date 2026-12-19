package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class sd extends com.yy.appbase.unifyconfig.config.a {
    private LinkedHashMap<String, VoiceRoomTagConfigData> a;
    private String b;
    private String c;

    class a implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ sd b;

        /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.sd$a$a, reason: collision with other inner class name */
        class RunnableC0790a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0790a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.a;
                r0.a.a(sd.b(r0.b));
            }
        }

        class b implements Runnable {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.a;
                b r1 = r0.a;
                if (r1 == null) goto L6;
                r1.a(sd.b(r0.b));
                return;
            }
        }

        a(sd r1, b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r1 = com.yy.base.utils.json.a.f(sd.a(this.b));     // Catch: Throwable -> L13
            sd.b(this.b).clear();     // Catch: Throwable -> L13
            JSONArray r2 = r1.getJSONArray("tags");     // Catch: Throwable -> L13
            int r3 = 0;
        L5:
            if (r3 >= r2.length()) goto L11;
            JSONObject r4 = r2.optJSONObject(r3);     // Catch: Throwable -> L13
            if (r4 == null) goto L10;
            sd.c(this.b, r4);     // Catch: Throwable -> L13
        L10:
            r3 = r3 + 1;     // Catch: Throwable -> L13
            goto L5
        L11:
            com.yy.base.taskexecutor.u.W(new RunnableC0790a(this));     // Catch: Throwable -> L13
            return;
        L13:
            com.yy.base.logger.m.l("VoiceRoomTagConfigData", "parseLocalConfig %s", new Object[]{sd.a(this.b)});
            com.yy.base.taskexecutor.u.W(new b(this));
        }
    }

    public interface b {
        void a(LinkedHashMap<String, VoiceRoomTagConfigData> r1);
    }

    public sd() {
        this.a = new LinkedHashMap();
        this.b = "1005";
        this.c = "{\"tags\":[{\"tagname\":\"Chat\",\"tagId\":\"1001\",\"tagcolor\":\"#2889e3\",\"tagicon\":\"https://o-id.ihago.net/ikxd/eee988faef25d710e8a31b36f3487a5f/chatroomIcon.png\",\"roomnamelist\":[\"Chat at night\",\"Talk about your first love\",\"Emotional hollow\",\"Tell your secret\",\"Travel experience\",\"Chat movie\",\"Ghost story\",\"Chat in the same city\"]},{\"tagname\":\"Games\",\"tagId\":\"1002\",\"tagcolor\":\"#f3ab2d\",\"tagicon\":\"https://o-id.ihago.net/ikxd/534bafaf4fb1333d9e627a69a97e17f6/gameIcon.png\",\"roomnamelist\":[\"Talk while playing\",\"The game is coming\",\"Who dares to challenge me?\"]},{\"tagname\":\"Make Friends\",\"tagId\":\"1003\",\"tagcolor\":\"#a955ff\",\"tagicon\":\"https://o-id.ihago.net/ikxd/1e824dd1a2eda62757d2672c9d4822d2/makeFriendIcon.png\",\"roomnamelist\":[\"Friends themed Party\",\"Let's introduce ourselves\",\"Nice to meet you\"]},{\"tagname\":\"Date\",\"tagId\":\"1004\",\"tagcolor\":\"#ff6196\",\"tagicon\":\"https://o-id.ihago.net/ikxd/08dc7485df6ba42659e78f9b13703e5d/dateIcon.png\",\"roomnamelist\":[\"Discover soul mate\",\"Let's date together\",\"Lonely soul gathering\"]}]}";
    }

    static /* synthetic */ String a(sd r0) {
        return r0.c;
    }

    static /* synthetic */ LinkedHashMap b(sd r0) {
        return r0.a;
    }

    static /* synthetic */ void c(sd r0, JSONObject r1) {
        r0.parseItem(r1);
    }

    private void parseItem(JSONObject r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        VoiceRoomTagConfigData r0 = (VoiceRoomTagConfigData) com.yy.base.utils.json.a.j(r4.toString(), VoiceRoomTagConfigData.class);     // Catch: Throwable -> L6
        this.a.put(r0.getTagId(), r0);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.yy.base.logger.m.e("VoiceRoomTagConfigData", th);
        com.yy.base.logger.m.l("VoiceRoomTagConfigData", "parseItem value %s", new Object[]{r4});
    }

    public void d(b r2) {
        com.yy.base.taskexecutor.u.q(new a(this, r2));
    }

    public LinkedHashMap<String, VoiceRoomTagConfigData> e() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.VOICE_ROOM_TAGS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        com.yy.base.logger.m.o();
        if (com.yy.base.utils.p1.E(r7) == false) goto L22;
        r7 = this.c;
    L22:
        JSONObject r3 = com.yy.base.utils.json.a.f(r7);     // Catch: Throwable -> L20
        this.a.clear();     // Catch: Throwable -> L20
        if (r3.has("tags") == false) goto L17;
        JSONArray r1 = r3.getJSONArray("tags");     // Catch: Throwable -> L20
        int r4 = 0;
    L10:
        if (r4 >= r1.length()) goto L17;
        JSONObject r5 = r1.optJSONObject(r4);     // Catch: Throwable -> L20
        if (r5 == null) goto L15;
        parseItem(r5);     // Catch: Throwable -> L20
    L15:
        r4 = r4 + 1;     // Catch: Throwable -> L20
    L17:
        if (r3.has("singtagid") == false) goto L27;
        this.b = r3.getString("singtagid");     // Catch: Throwable -> L20
        return;
    L27:
        return;
    L20:
        com.yy.base.logger.m.l("VoiceRoomTagConfigData", "parseConfig %s", new Object[]{r7});
    }
}
