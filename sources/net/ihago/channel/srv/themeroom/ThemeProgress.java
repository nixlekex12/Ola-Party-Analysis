package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeProgress extends AndroidMessage<ThemeProgress, Builder> {
    public static final ProtoAdapter<ThemeProgress> ADAPTER = null;
    public static final Parcelable.Creator<ThemeProgress> CREATOR = null;
    public static final String DEFAULT_BG_IMG = "";
    public static final String DEFAULT_COLOR_AFTER = "";
    public static final String DEFAULT_COLOR_BEFORE = "";
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_THEME_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String bg_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String color_after;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String color_before;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    public static final class Builder extends Message.Builder<ThemeProgress, Builder> {
        public String bg_img;
        public String color_after;
        public String color_before;
        public String icon;
        public int theme_id;

        public Builder() {
        }

        public Builder bg_img(String r1) {
            this.bg_img = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeProgress build() {
            return new ThemeProgress(Integer.valueOf(this.theme_id), this.icon, this.bg_img, this.color_before, this.color_after, super.buildUnknownFields());
        }

        public Builder color_after(String r1) {
            this.color_after = r1;
            return this;
        }

        public Builder color_before(String r1) {
            this.color_before = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeProgress> r0 = ProtoAdapter.newMessageAdapter(ThemeProgress.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
    }

    public ThemeProgress(Integer r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ThemeProgress(Integer r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.theme_id = r2;
        this.icon = r3;
        this.bg_img = r4;
        this.color_before = r5;
        this.color_after = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeProgress) == true) goto L8;
        return false;
    L8:
        ThemeProgress r6 = (ThemeProgress) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L21;
        if (Internal.equals(this.icon, r6.icon) == false) goto L21;
        if (Internal.equals(this.bg_img, r6.bg_img) == false) goto L21;
        if (Internal.equals(this.color_before, r6.color_before) == false) goto L21;
        if (Internal.equals(this.color_after, r6.color_after) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.bg_img;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.color_before;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.color_after;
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
        r0.theme_id = this.theme_id.intValue();
        r0.icon = this.icon;
        r0.bg_img = this.bg_img;
        r0.color_before = this.color_before;
        r0.color_after = this.color_after;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
