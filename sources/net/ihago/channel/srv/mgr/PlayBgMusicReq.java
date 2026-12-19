package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PlayBgMusicReq extends AndroidMessage<PlayBgMusicReq, Builder> {
    public static final ProtoAdapter<PlayBgMusicReq> ADAPTER = null;
    public static final Parcelable.Creator<PlayBgMusicReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_MANUAL = null;
    public static final Boolean DEFAULT_PLAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean manual;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean play;

    public static final class Builder extends Message.Builder<PlayBgMusicReq, Builder> {
        public String cid;
        public boolean manual;
        public boolean play;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayBgMusicReq build() {
            return new PlayBgMusicReq(this.cid, Boolean.valueOf(this.play), Boolean.valueOf(this.manual), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder manual(Boolean r1) {
            this.manual = r1.booleanValue();
            return this;
        }

        public Builder play(Boolean r1) {
            this.play = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PlayBgMusicReq> r0 = ProtoAdapter.newMessageAdapter(PlayBgMusicReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_PLAY = r1;
        DEFAULT_MANUAL = r1;
    }

    public PlayBgMusicReq(String r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PlayBgMusicReq(String r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cid = r2;
        this.play = r3;
        this.manual = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlayBgMusicReq) == true) goto L8;
        return false;
    L8:
        PlayBgMusicReq r6 = (PlayBgMusicReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.play, r6.play) == false) goto L17;
        if (Internal.equals(this.manual, r6.manual) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.play;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.manual;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.play = this.play.booleanValue();
        r0.manual = this.manual.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
