package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CoThemeTaskFailed extends AndroidMessage<CoThemeTaskFailed, Builder> {
    public static final ProtoAdapter<CoThemeTaskFailed> ADAPTER = null;
    public static final Parcelable.Creator<CoThemeTaskFailed> CREATOR = null;
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Integer DEFAULT_THEME_TASK_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer theme_task_id;

    public static final class Builder extends Message.Builder<CoThemeTaskFailed, Builder> {
        public int theme_id;
        public int theme_task_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoThemeTaskFailed build() {
            return new CoThemeTaskFailed(Integer.valueOf(this.theme_id), Integer.valueOf(this.theme_task_id), super.buildUnknownFields());
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder theme_task_id(Integer r1) {
            this.theme_task_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CoThemeTaskFailed> r0 = ProtoAdapter.newMessageAdapter(CoThemeTaskFailed.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_THEME_TASK_ID = 0;
    }

    public CoThemeTaskFailed(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CoThemeTaskFailed(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.theme_id = r2;
        this.theme_task_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoThemeTaskFailed) == true) goto L8;
        return false;
    L8:
        CoThemeTaskFailed r6 = (CoThemeTaskFailed) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L15;
        if (Internal.equals(this.theme_task_id, r6.theme_task_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.theme_task_id;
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
        r0.theme_id = this.theme_id.intValue();
        r0.theme_task_id = this.theme_task_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
