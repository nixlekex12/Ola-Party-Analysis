package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CoThemeInfo extends AndroidMessage<CoThemeInfo, Builder> {
    public static final ProtoAdapter<CoThemeInfo> ADAPTER = null;
    public static final Parcelable.Creator<CoThemeInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeInfo#ADAPTER", tag = 1)
    public final ThemeInfo theme_info;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeOpenTask#ADAPTER", tag = 2)
    public final ThemeOpenTask theme_task_info;

    public static final class Builder extends Message.Builder<CoThemeInfo, Builder> {
        public ThemeInfo theme_info;
        public ThemeOpenTask theme_task_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoThemeInfo build() {
            return new CoThemeInfo(this.theme_info, this.theme_task_info, super.buildUnknownFields());
        }

        public Builder theme_info(ThemeInfo r1) {
            this.theme_info = r1;
            return this;
        }

        public Builder theme_task_info(ThemeOpenTask r1) {
            this.theme_task_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CoThemeInfo> r0 = ProtoAdapter.newMessageAdapter(CoThemeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CoThemeInfo(ThemeInfo r2, ThemeOpenTask r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CoThemeInfo(ThemeInfo r2, ThemeOpenTask r3, ByteString r4) {
        super(ADAPTER, r4);
        this.theme_info = r2;
        this.theme_task_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoThemeInfo) == true) goto L8;
        return false;
    L8:
        CoThemeInfo r6 = (CoThemeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.theme_info, r6.theme_info) == false) goto L15;
        if (Internal.equals(this.theme_task_info, r6.theme_task_info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        ThemeInfo r2 = this.theme_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ThemeOpenTask r6 = this.theme_task_info;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_info = this.theme_info;
        r0.theme_task_info = this.theme_task_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
