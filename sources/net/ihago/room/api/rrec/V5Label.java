package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class V5Label extends AndroidMessage<V5Label, Builder> {
    public static final ProtoAdapter<V5Label> ADAPTER = null;
    public static final Parcelable.Creator<V5Label> CREATOR = null;
    public static final String DEFAULT_BACKGROUND = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_MSG = "";
    public static final Integer DEFAULT_STYLE = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<V5Label, Builder> {
        public String background;
        public long id;
        public String msg;
        public int style;
        public String url;

        public Builder() {
        }

        public Builder background(String r1) {
            this.background = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public V5Label build() {
            return new V5Label(Long.valueOf(this.id), Integer.valueOf(this.style), this.url, this.msg, this.background, super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder style(Integer r1) {
            this.style = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<V5Label> r0 = ProtoAdapter.newMessageAdapter(V5Label.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_STYLE = 0;
    }

    public V5Label(Long r8, Integer r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public V5Label(Long r2, Integer r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.id = r2;
        this.style = r3;
        this.url = r4;
        this.msg = r5;
        this.background = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof V5Label) == true) goto L8;
        return false;
    L8:
        V5Label r6 = (V5Label) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.style, r6.style) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (Internal.equals(this.msg, r6.msg) == false) goto L21;
        if (Internal.equals(this.background, r6.background) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.style;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.background;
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
        r0.id = this.id.longValue();
        r0.style = this.style.intValue();
        r0.url = this.url;
        r0.msg = this.msg;
        r0.background = this.background;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
