package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpgradeCoThemeTask extends AndroidMessage<UpgradeCoThemeTask, Builder> {
    public static final ProtoAdapter<UpgradeCoThemeTask> ADAPTER = null;
    public static final Parcelable.Creator<UpgradeCoThemeTask> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeOpenTask#ADAPTER", tag = 1)
    public final ThemeOpenTask theme_open_task;

    public static final class Builder extends Message.Builder<UpgradeCoThemeTask, Builder> {
        public ThemeOpenTask theme_open_task;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpgradeCoThemeTask build() {
            return new UpgradeCoThemeTask(this.theme_open_task, super.buildUnknownFields());
        }

        public Builder theme_open_task(ThemeOpenTask r1) {
            this.theme_open_task = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpgradeCoThemeTask> r0 = ProtoAdapter.newMessageAdapter(UpgradeCoThemeTask.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpgradeCoThemeTask(ThemeOpenTask r2) {
        this(r2, ByteString.EMPTY);
    }

    public UpgradeCoThemeTask(ThemeOpenTask r2, ByteString r3) {
        super(ADAPTER, r3);
        this.theme_open_task = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpgradeCoThemeTask) == true) goto L8;
        return false;
    L8:
        UpgradeCoThemeTask r6 = (UpgradeCoThemeTask) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.theme_open_task, r6.theme_open_task) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        ThemeOpenTask r2 = this.theme_open_task;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_open_task = this.theme_open_task;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
