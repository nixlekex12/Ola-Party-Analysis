package tv.athena.live.base.manager;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    private static final String b = "tv.athena.live.component.business.broadcasting.BroadcastComponent";
    private static final String c = "tv.athena.live.component.business.link_mic.LinkMicComponent";
    private static final String d = "tv.athena.live.component.business.videoarea.VideoAreaComponent";
    private static final String e = "tv.athena.live.component.business.roominfo.RoomInfoComponent";
    private static final String f = "tv.athena.live.component.business.audience.AudienceComponent";
    private static final String g = "tv.athena.live.component.business.report.ReportComponent";
    private static final String h = "tv.athena.live.component.business.activitybar.ActivityBarComponent";
    private static final String i = "tv.athena.live.component.business.channel.ChannelComponent";
    private static final String j = "tv.athena.live.component.business.admin.AdminComponent";
    private static final String k = "tv.athena.live.component.business.chatroom.ChatRoomComponent";
    private static final String l = "tv.athena.live.component.business.roomInfov2.RoomInfoV2Component";
    private static final String m = "tv.athena.live.component.business.wath.WatchComponent";
    public static final C2845b n = null;
    private final ArrayList<String> a;

    @Metadata
    public static final class a {

        @NotNull
        private final b a;

        public a() {
            this.a = new b(null);
        }

        @NotNull
        public final a a() {
            if (b.b(this.a).contains(b.a()) == true) goto L5;
            b.b(this.a).add(b.a());
        L5:
            return this;
        }

        @NotNull
        public final b b() {
            return this.a;
        }

        @NotNull
        public final a c() {
            if (b.b(this.a).contains(b.c()) == true) goto L5;
            b.b(this.a).add(b.c());
        L5:
            return this;
        }

        @NotNull
        public final a d() {
            if (b.b(this.a).contains(b.d()) == true) goto L5;
            b.b(this.a).add(b.d());
        L5:
            return this;
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.base.manager.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2845b {
        private C2845b() {
        }

        public /* synthetic */ C2845b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new C2845b(null);
        b = "tv.athena.live.component.business.broadcasting.BroadcastComponent";
        c = "tv.athena.live.component.business.link_mic.LinkMicComponent";
        d = "tv.athena.live.component.business.videoarea.VideoAreaComponent";
        e = "tv.athena.live.component.business.roominfo.RoomInfoComponent";
        f = "tv.athena.live.component.business.audience.AudienceComponent";
        g = "tv.athena.live.component.business.report.ReportComponent";
        h = "tv.athena.live.component.business.activitybar.ActivityBarComponent";
        i = "tv.athena.live.component.business.channel.ChannelComponent";
        j = "tv.athena.live.component.business.admin.AdminComponent";
        k = "tv.athena.live.component.business.chatroom.ChatRoomComponent";
        l = "tv.athena.live.component.business.roomInfov2.RoomInfoV2Component";
        m = "tv.athena.live.component.business.wath.WatchComponent";
    }

    private b() {
        this.a = new ArrayList();
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ String a() {
        return b;
    }

    public static final /* synthetic */ ArrayList b(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ String c() {
        return l;
    }

    public static final /* synthetic */ String d() {
        return m;
    }

    @NotNull
    public List<String> e() {
        return this.a;
    }
}
