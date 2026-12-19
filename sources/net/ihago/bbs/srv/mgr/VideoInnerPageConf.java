package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class VideoInnerPageConf extends AndroidMessage<VideoInnerPageConf, Builder> {
    public static final ProtoAdapter<VideoInnerPageConf> ADAPTER = null;
    public static final Parcelable.Creator<VideoInnerPageConf> CREATOR = null;
    public static final Boolean DEFAULT_ENABLE_AUTO_PLAY = null;
    public static final Boolean DEFAULT_ENABLE_SLIDE = null;
    public static final Integer DEFAULT_POST_PG_SOURCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean enable_auto_play;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean enable_slide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer post_pg_source;

    public static final class Builder extends Message.Builder<VideoInnerPageConf, Builder> {
        public boolean enable_auto_play;
        public boolean enable_slide;
        public int post_pg_source;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VideoInnerPageConf build() {
            return new VideoInnerPageConf(Integer.valueOf(this.post_pg_source), Boolean.valueOf(this.enable_slide), Boolean.valueOf(this.enable_auto_play), super.buildUnknownFields());
        }

        public Builder enable_auto_play(Boolean r1) {
            this.enable_auto_play = r1.booleanValue();
            return this;
        }

        public Builder enable_slide(Boolean r1) {
            this.enable_slide = r1.booleanValue();
            return this;
        }

        public Builder post_pg_source(Integer r1) {
            this.post_pg_source = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<VideoInnerPageConf> r0 = ProtoAdapter.newMessageAdapter(VideoInnerPageConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POST_PG_SOURCE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ENABLE_SLIDE = r1;
        DEFAULT_ENABLE_AUTO_PLAY = r1;
    }

    public VideoInnerPageConf(Integer r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public VideoInnerPageConf(Integer r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.post_pg_source = r2;
        this.enable_slide = r3;
        this.enable_auto_play = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VideoInnerPageConf) == true) goto L8;
        return false;
    L8:
        VideoInnerPageConf r6 = (VideoInnerPageConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.post_pg_source, r6.post_pg_source) == false) goto L17;
        if (Internal.equals(this.enable_slide, r6.enable_slide) == false) goto L17;
        if (Internal.equals(this.enable_auto_play, r6.enable_auto_play) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.post_pg_source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.enable_slide;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.enable_auto_play;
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
        r0.post_pg_source = this.post_pg_source.intValue();
        r0.enable_slide = this.enable_slide.booleanValue();
        r0.enable_auto_play = this.enable_auto_play.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
