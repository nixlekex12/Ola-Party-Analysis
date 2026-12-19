package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.edge.SceneExpireRemindNotify#ADAPTER", tag = 11)
    public final SceneExpireRemindNotify scene_expire_remind;

    @WireField(adapter = "net.ihago.channel.srv.edge.ScreenCaptureLimitNotify#ADAPTER", tag = 12)
    public final ScreenCaptureLimitNotify screen_capture_limit;

    @WireField(adapter = "net.ihago.channel.srv.edge.TeamUpMicQueueNotify#ADAPTER", tag = 10)
    public final TeamUpMicQueueNotify team_up_mic_queue;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public Header header;
        public SceneExpireRemindNotify scene_expire_remind;
        public ScreenCaptureLimitNotify screen_capture_limit;
        public TeamUpMicQueueNotify team_up_mic_queue;
        public int uri;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, Integer.valueOf(this.uri), this.uris, this.team_up_mic_queue, this.scene_expire_remind, this.screen_capture_limit, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder scene_expire_remind(SceneExpireRemindNotify r1) {
            this.scene_expire_remind = r1;
            return this;
        }

        public Builder screen_capture_limit(ScreenCaptureLimitNotify r1) {
            this.screen_capture_limit = r1;
            return this;
        }

        public Builder team_up_mic_queue(TeamUpMicQueueNotify r1) {
            this.team_up_mic_queue = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public Notify(Header r9, Integer r10, List<Integer> r11, TeamUpMicQueueNotify r12, SceneExpireRemindNotify r13, ScreenCaptureLimitNotify r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Notify(Header r2, Integer r3, List<Integer> r4, TeamUpMicQueueNotify r5, SceneExpireRemindNotify r6, ScreenCaptureLimitNotify r7, ByteString r8) {
        super(ADAPTER, r8);
        this.header = r2;
        this.uri = r3;
        this.uris = Internal.immutableCopyOf("uris", r4);
        this.team_up_mic_queue = r5;
        this.scene_expire_remind = r6;
        this.screen_capture_limit = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (this.uris.equals(r6.uris) == false) goto L23;
        if (Internal.equals(this.team_up_mic_queue, r6.team_up_mic_queue) == false) goto L23;
        if (Internal.equals(this.scene_expire_remind, r6.scene_expire_remind) == false) goto L23;
        if (Internal.equals(this.screen_capture_limit, r6.screen_capture_limit) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.uris.hashCode()) * 37;
        TeamUpMicQueueNotify r9 = this.team_up_mic_queue;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SceneExpireRemindNotify r12 = this.scene_expire_remind;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ScreenCaptureLimitNotify r15 = this.screen_capture_limit;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.uris = Internal.copyOf(this.uris);
        r0.team_up_mic_queue = this.team_up_mic_queue;
        r0.scene_expire_remind = this.scene_expire_remind;
        r0.screen_capture_limit = this.screen_capture_limit;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
