package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PopStageThemePreviewPane extends AndroidMessage<PopStageThemePreviewPane, Builder> {
    public static final ProtoAdapter<PopStageThemePreviewPane> ADAPTER = null;
    public static final Parcelable.Creator<PopStageThemePreviewPane> CREATOR = null;
    public static final Integer DEFAULT_POP_LEVEL = null;
    public static final Integer DEFAULT_POP_LEVEL_BEGIN = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer pop_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer pop_level_begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String url;

    public static final class Builder extends Message.Builder<PopStageThemePreviewPane, Builder> {
        public int pop_level;
        public int pop_level_begin;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopStageThemePreviewPane build() {
            return new PopStageThemePreviewPane(Integer.valueOf(this.pop_level), Integer.valueOf(this.pop_level_begin), this.url, super.buildUnknownFields());
        }

        public Builder pop_level(Integer r1) {
            this.pop_level = r1.intValue();
            return this;
        }

        public Builder pop_level_begin(Integer r1) {
            this.pop_level_begin = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PopStageThemePreviewPane> r0 = ProtoAdapter.newMessageAdapter(PopStageThemePreviewPane.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POP_LEVEL = 0;
        DEFAULT_POP_LEVEL_BEGIN = 0;
    }

    public PopStageThemePreviewPane(Integer r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PopStageThemePreviewPane(Integer r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.pop_level = r2;
        this.pop_level_begin = r3;
        this.url = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopStageThemePreviewPane) == true) goto L8;
        return false;
    L8:
        PopStageThemePreviewPane r6 = (PopStageThemePreviewPane) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.pop_level, r6.pop_level) == false) goto L17;
        if (Internal.equals(this.pop_level_begin, r6.pop_level_begin) == false) goto L17;
        if (Internal.equals(this.url, r6.url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.pop_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.pop_level_begin;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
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
        r0.pop_level = this.pop_level.intValue();
        r0.pop_level_begin = this.pop_level_begin.intValue();
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
