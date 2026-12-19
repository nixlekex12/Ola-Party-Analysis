package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySetVideo extends AndroidMessage<NotifySetVideo, Builder> {
    public static final ProtoAdapter<NotifySetVideo> ADAPTER = null;
    public static final Parcelable.Creator<NotifySetVideo> CREATOR = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    public static final Integer DEFAULT_VIDEO_BAN = null;
    public static final Integer DEFAULT_VIDEO_CLOSE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer video_ban;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer video_close;

    public static final class Builder extends Message.Builder<NotifySetVideo, Builder> {
        public int seat;
        public long uid;
        public int video_ban;
        public int video_close;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySetVideo build() {
            return new NotifySetVideo(Integer.valueOf(this.seat), Long.valueOf(this.uid), Integer.valueOf(this.video_ban), Integer.valueOf(this.video_close), super.buildUnknownFields());
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder video_ban(Integer r1) {
            this.video_ban = r1.intValue();
            return this;
        }

        public Builder video_close(Integer r1) {
            this.video_close = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifySetVideo> r0 = ProtoAdapter.newMessageAdapter(NotifySetVideo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0;
        DEFAULT_UID = 0L;
        DEFAULT_VIDEO_BAN = 0;
        DEFAULT_VIDEO_CLOSE = 0;
    }

    public NotifySetVideo(Integer r7, Long r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NotifySetVideo(Integer r2, Long r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.seat = r2;
        this.uid = r3;
        this.video_ban = r4;
        this.video_close = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySetVideo) == true) goto L8;
        return false;
    L8:
        NotifySetVideo r6 = (NotifySetVideo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.seat, r6.seat) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.video_ban, r6.video_ban) == false) goto L19;
        if (Internal.equals(this.video_close, r6.video_close) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.seat;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.video_ban;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.video_close;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seat = this.seat.intValue();
        r0.uid = this.uid.longValue();
        r0.video_ban = this.video_ban.intValue();
        r0.video_close = this.video_close.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
