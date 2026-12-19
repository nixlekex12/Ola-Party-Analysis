package com.squareup.wire.internal;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.EnumAdapter;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class FieldBinding<M extends Message<M, B>, B extends Message.Builder<M, B>> {
    private ProtoAdapter<Object> adapter;
    private final String adapterString;
    private final Field builderField;
    private final Method builderMethod;
    private final Class<B> builderType;
    private Object defaultValue;
    private Field enumValueBuilderField;
    private Field enumValueMsgField;
    private boolean hadReflectDefaultValue;
    private ProtoAdapter<?> keyAdapter;
    private final String keyAdapterString;

    @NotNull
    private final WireField.Label label;
    private final Field messageField;

    @NotNull
    private final String name;
    private final boolean redacted;
    private final boolean returnDefaultValue;
    private ProtoAdapter<?> singleAdapter;
    private final int tag;

    public FieldBinding(@NotNull WireField r3, @NotNull Field r4, @NotNull Class<B> r5) {
        Intrinsics.g(r3, "wireField");
        Intrinsics.g(r4, "messageField");
        Intrinsics.g(r5, "builderType");
        this.messageField = r4;
        this.builderType = r5;
        this.label = r3.label();
        String r0 = r4.getName();
        Intrinsics.d(r0, "messageField.name");
        this.name = r0;
        this.tag = r3.tag();
        this.returnDefaultValue = r3.returnDefaultValue();
        this.keyAdapterString = r3.keyAdapter();
        this.adapterString = r3.adapter();
        this.redacted = r3.redacted();
        this.builderField = getBuilderField(r5, r0);
        Class<?> r6 = r4.getType();
        Intrinsics.d(r6, "messageField.type");
        this.builderMethod = getBuilderMethod(r5, r0, r6);
    }

    private final String enumValueName(String r3) {
        return "_" + r3 + "_value";
    }

    private final Field getBuilderField(Class<?> r4, String r5) {
        Field r0 = r4.getDeclaredField(r5);     // Catch: NoSuchFieldException -> L4
        Intrinsics.d(r0, "builderType.getDeclaredField(name)");     // Catch: NoSuchFieldException -> L4
        return r0;
    L4:
        e = move-exception;
        e.printStackTrace();
        throw new AssertionError("No builder field " + r4.getName() + '.' + r5);
    }

    private final Method getBuilderMethod(Class<?> r4, String r5, Class<?> r6) {
        Method r0 = r4.getMethod(r5, new Class[]{r6});     // Catch: NoSuchMethodException -> L5
        Intrinsics.d(r0, "builderType.getMethod(name, type)");     // Catch: NoSuchMethodException -> L5
        return r0;
    L6:
        throw new AssertionError("No builder method " + r4.getName() + '.' + r5 + '(' + r6.getName() + ')');
    }

    private final Object getDefaultValue() {
        if (this.defaultValue != null) goto L23;
        if (this.hadReflectDefaultValue == true) goto L20;
        StringBuilder r0 = new StringBuilder();
        r0.append("DEFAULT_");
        String r1 = this.name;
        Locale r2 = Locale.US;
        Intrinsics.d(r2, "Locale.US");
        if (r1 == null) goto L18;
        String r3 = r1.toUpperCase(r2);
        Intrinsics.d(r3, "(this as java.lang.String).toUpperCase(locale)");
        r0.append(r3);
        String r4 = r0.toString();
        Field r5 = this.messageField.getDeclaringClass().getField(r4);     // Catch: Throwable -> L11 Exception -> L13
        Intrinsics.d(r5, "messageField.declaringCl…etField(defaultFieldName)");     // Catch: Throwable -> L11 Exception -> L13
        this.defaultValue = r5.get(null);     // Catch: Throwable -> L11 Exception -> L13
    L14:
        this.hadReflectDefaultValue = true;
        goto L20
    L11:
        th = move-exception;
        this.hadReflectDefaultValue = true;
        throw th;
    L13:
        this.defaultValue = adapter$wire_runtime().decode(ByteString.EMPTY);     // Catch: Throwable -> L11
        goto L14
    L18:
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    L20:
        if (this.defaultValue != null) goto L23;
        this.defaultValue = adapter$wire_runtime().decode(ByteString.EMPTY);
    L23:
        return this.defaultValue;
    }

    @NotNull
    public final ProtoAdapter<Object> adapter$wire_runtime() {
        ProtoAdapter<Object> r0 = this.adapter;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (isMap() == false) goto L21;
        ProtoAdapter<?> r1 = keyAdapter();
        if (r1 == null) goto L20;
        ProtoAdapter<?> r2 = singleAdapter();
        if (r2 == null) goto L18;
        ProtoAdapter<Object> r3 = ProtoAdapter.Companion.newMapAdapter(r1, r2);
        if (r3 == null) goto L16;
        this.adapter = r3;
        return r3;
    L16:
        throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
    L18:
        throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
    L20:
        throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
    L21:
        ProtoAdapter<?> r4 = singleAdapter().withLabel$wire_runtime(this.label);
        if (r4 == null) goto L26;
        this.adapter = r4;
        return r4;
    L26:
        throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
    }

    public final void defaultValue$wire_runtime(@NotNull B r2) {
        Intrinsics.g(r2, "builder");
        Object r0 = getDefaultValue();
        if (r0 == null) goto L6;
        value$wire_runtime(r2, r0);
        return;
    }

    @Nullable
    public final Object get(@NotNull M r2) {
        Intrinsics.g(r2, CrashHianalyticsData.MESSAGE);
        return this.messageField.get(r2);
    }

    public final int getEnumValue(@NotNull M r5) {
        Intrinsics.g(r5, CrashHianalyticsData.MESSAGE);
        Object r1 = null;
        if (this.enumValueMsgField != null) goto L10;
        ProtoAdapter<Object> r0 = adapter$wire_runtime();
        if ((r0 instanceof EnumAdapter) == true) goto L8;
        r0 = null;
    L8:
        if (((EnumAdapter) r0) == null) goto L10;
        this.enumValueMsgField = getBuilderField(r5.getClass(), enumValueName(this.name));
    L10:
        Field r2 = this.enumValueMsgField;
        if (r2 == null) goto L20;
        r2.setAccessible(true);
        Object r6 = r2.get(r5);
        if ((r6 instanceof Integer) == false) goto L16;
        r1 = r6;
    L16:
        Integer r3 = (Integer) r1;
        if (r3 != null) goto L19;
        return -1;
    L19:
        return r3.intValue();
    L20:
        return -1;
    }

    @Nullable
    public final Object getFromBuilder$wire_runtime(@NotNull B r2) {
        Intrinsics.g(r2, "builder");
        return this.builderField.get(r2);
    }

    @NotNull
    public final WireField.Label getLabel() {
        return this.label;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getRedacted() {
        return this.redacted;
    }

    public final boolean getReturnDefaultValue() {
        return this.returnDefaultValue;
    }

    public final int getTag() {
        return this.tag;
    }

    public final boolean isMap() {
        if (this.keyAdapterString.length() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final ProtoAdapter<?> keyAdapter() {
        ProtoAdapter<?> r0 = this.keyAdapter;
        if (r0 != null) goto L7;
        ProtoAdapter<?> r1 = ProtoAdapter.Companion.get(this.keyAdapterString);
        this.keyAdapter = r1;
        return r1;
    L7:
        return r0;
    }

    public final void set(@NotNull B r4, @Nullable Object r5) {
        Intrinsics.g(r4, "builder");
        if (this.label.isOneOf() == false) goto L5;
        this.builderMethod.invoke(r4, new Object[]{r5});
        return;
    L5:
        this.builderField.set(r4, r5);
    }

    public final void setEnumValue(@NotNull B r3, int r4) {
        Intrinsics.g(r3, "builder");
        if (this.enumValueBuilderField != null) goto L10;
        ProtoAdapter<Object> r0 = adapter$wire_runtime();
        if ((r0 instanceof EnumAdapter) == true) goto L8;
        r0 = null;
    L8:
        if (((EnumAdapter) r0) == null) goto L10;
        String r1 = enumValueName(this.name);
        this.enumValueBuilderField = getBuilderField(this.builderType, r1);
    L10:
        Field r2 = this.enumValueBuilderField;
        if (r2 == null) goto L14;
        r2.setAccessible(true);
        r2.set(r3, Integer.valueOf(r4));
        return;
    }

    @NotNull
    public final ProtoAdapter<?> singleAdapter() {
        ProtoAdapter<?> r0 = this.singleAdapter;
        if (r0 != null) goto L7;
        ProtoAdapter<?> r1 = ProtoAdapter.Companion.get(this.adapterString);
        this.singleAdapter = r1;
        return r1;
    L7:
        return r0;
    }

    public final void value$wire_runtime(@NotNull B r5, @NotNull Object r6) {
        Intrinsics.g(r5, "builder");
        Intrinsics.g(r6, "value");
        Class<?> r2 = null;
        if (this.label.isRepeated() == false) goto L19;
        Object r0 = getFromBuilder$wire_runtime(r5);
        if (e0.n(r0) == false) goto L11;
        if (r0 == null) goto L9;
        e0.c(r0).add(r6);
        return;
    L9:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>");
    L11:
        if ((r0 instanceof List) == false) goto L14;
        List r1 = r.X0((Collection) r0);
        r1.add(r6);
        Object r3 = r1;
    L13:
        set(r5, r3);
        return;
    L14:
        if (r0 == null) goto L17;
        r2 = r0.getClass();
    L17:
        throw new ClassCastException("Expected a list type, got " + r2 + '.');
    L19:
        if (this.keyAdapterString.length() <= 0) goto L21;
        boolean r4 = true;
    L22:
        if (r4 == false) goto L33;
        Object r7 = getFromBuilder$wire_runtime(r5);
        if (e0.o(r7) == false) goto L27;
        ((Map) r7).putAll((Map) r6);
        return;
    L27:
        if ((r7 instanceof Map) == false) goto L29;
        Map r8 = j0.A((Map) r7);
        r8.putAll((Map) r6);
        r3 = r8;
        goto L13
    L29:
        if (r7 == null) goto L32;
        r2 = r7.getClass();
    L32:
        throw new ClassCastException("Expected a map type, got " + r2 + '.');
    L33:
        set(r5, r6);
        return;
    L21:
        r4 = false;
        goto L22
    }
}
