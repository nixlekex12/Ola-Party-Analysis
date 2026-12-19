package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class YoutuParam extends AndroidMessage<YoutuParam, Builder> {
    public static final ProtoAdapter<YoutuParam> ADAPTER = null;
    public static final Parcelable.Creator<YoutuParam> CREATOR = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_OPEN_LINK = "";
    public static final String DEFAULT_THUMB = "";
    public static final Integer DEFAULT_THUMB_H = null;
    public static final Integer DEFAULT_THUMB_W = null;
    public static final String DEFAULT_TITLE = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String open_link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String thumb;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer thumb_h;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer thumb_w;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer type;

    public static final class Builder extends Message.Builder<YoutuParam, Builder> {
        public String desc;
        public String open_link;
        public String thumb;
        public int thumb_h;
        public int thumb_w;
        public String title;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public YoutuParam build() {
            return new YoutuParam(this.title, this.desc, Integer.valueOf(this.type), this.thumb, Integer.valueOf(this.thumb_w), Integer.valueOf(this.thumb_h), this.open_link, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder open_link(String r1) {
            this.open_link = r1;
            return this;
        }

        public Builder thumb(String r1) {
            this.thumb = r1;
            return this;
        }

        public Builder thumb_h(Integer r1) {
            this.thumb_h = r1.intValue();
            return this;
        }

        public Builder thumb_w(Integer r1) {
            this.thumb_w = r1.intValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<YoutuParam> r0 = ProtoAdapter.newMessageAdapter(YoutuParam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_THUMB_W = 0;
        DEFAULT_THUMB_H = 0;
    }

    public YoutuParam(String r10, String r11, Integer r12, String r13, Integer r14, Integer r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public YoutuParam(String r2, String r3, Integer r4, String r5, Integer r6, Integer r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.title = r2;
        this.desc = r3;
        this.type = r4;
        this.thumb = r5;
        this.thumb_w = r6;
        this.thumb_h = r7;
        this.open_link = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof YoutuParam) == true) goto L8;
        return false;
    L8:
        YoutuParam r6 = (YoutuParam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L25;
        if (Internal.equals(this.desc, r6.desc) == false) goto L25;
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(this.thumb, r6.thumb) == false) goto L25;
        if (Internal.equals(this.thumb_w, r6.thumb_w) == false) goto L25;
        if (Internal.equals(this.thumb_h, r6.thumb_h) == false) goto L25;
        if (Internal.equals(this.open_link, r6.open_link) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.desc;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.thumb;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.thumb_w;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.thumb_h;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.open_link;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.title = this.title;
        r0.desc = this.desc;
        r0.type = this.type.intValue();
        r0.thumb = this.thumb;
        r0.thumb_w = this.thumb_w.intValue();
        r0.thumb_h = this.thumb_h.intValue();
        r0.open_link = this.open_link;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
