package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeRecBanner extends AndroidMessage<ThemeRecBanner, Builder> {
    public static final ProtoAdapter<ThemeRecBanner> ADAPTER = null;
    public static final Parcelable.Creator<ThemeRecBanner> CREATOR = null;
    public static final Long DEFAULT_REC_BEGIN_TS = null;
    public static final Long DEFAULT_REC_END_TS = null;
    public static final String DEFAULT_REC_PIC = "";
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long rec_begin_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long rec_end_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String rec_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String theme_id;

    public static final class Builder extends Message.Builder<ThemeRecBanner, Builder> {
        public long rec_begin_ts;
        public long rec_end_ts;
        public String rec_pic;
        public String theme_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeRecBanner build() {
            return new ThemeRecBanner(this.theme_id, Long.valueOf(this.rec_begin_ts), Long.valueOf(this.rec_end_ts), this.rec_pic, super.buildUnknownFields());
        }

        public Builder rec_begin_ts(Long r3) {
            this.rec_begin_ts = r3.longValue();
            return this;
        }

        public Builder rec_end_ts(Long r3) {
            this.rec_end_ts = r3.longValue();
            return this;
        }

        public Builder rec_pic(String r1) {
            this.rec_pic = r1;
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeRecBanner> r0 = ProtoAdapter.newMessageAdapter(ThemeRecBanner.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REC_BEGIN_TS = 0L;
        DEFAULT_REC_END_TS = 0L;
    }

    public ThemeRecBanner(String r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ThemeRecBanner(String r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.theme_id = r2;
        this.rec_begin_ts = r3;
        this.rec_end_ts = r4;
        this.rec_pic = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeRecBanner) == true) goto L8;
        return false;
    L8:
        ThemeRecBanner r6 = (ThemeRecBanner) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L19;
        if (Internal.equals(this.rec_begin_ts, r6.rec_begin_ts) == false) goto L19;
        if (Internal.equals(this.rec_end_ts, r6.rec_end_ts) == false) goto L19;
        if (Internal.equals(this.rec_pic, r6.rec_pic) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.rec_begin_ts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.rec_end_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.rec_pic;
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
        r0.theme_id = this.theme_id;
        r0.rec_begin_ts = this.rec_begin_ts.longValue();
        r0.rec_end_ts = this.rec_end_ts.longValue();
        r0.rec_pic = this.rec_pic;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
