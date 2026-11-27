package com.udh.zaikoling.model;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
@Database(
        entities = {
                TarjetaEntity.class,
                ResultadoListeningEntity.class,
                RepasoTarjetaEntity.class
        },
        version = 5,
        exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract TarjetaDAO tarjetaDAO();
    public abstract ResultadoListeningDAO resultadoListeningDAO();
    public abstract RepasoTarjetaDAO repasoTarjetaDAO();
    private static volatile AppDatabase INSTANCE;
    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL(
                    "ALTER TABLE tarjetas ADD COLUMN nivel TEXT NOT NULL DEFAULT 'Basico'");}};
    static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS resultados_listening (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "palabra TEXT, " +
                            "respuesta TEXT, " +
                            "correcto INTEGER NOT NULL, " +
                            "nivel TEXT, " +
                            "fecha INTEGER NOT NULL)");}};
    static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL(
                    "ALTER TABLE tarjetas ADD COLUMN fechaUltimoRepaso INTEGER NOT NULL DEFAULT 0");
            database.execSQL(
                    "ALTER TABLE tarjetas ADD COLUMN fechaProximoRepaso INTEGER NOT NULL DEFAULT 0");
            database.execSQL(
                    "ALTER TABLE tarjetas ADD COLUMN intervaloDias INTEGER NOT NULL DEFAULT 0");}};
    static final Migration MIGRATION_4_5 = new Migration(4, 5) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS repasos_tarjetas (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "idTarjeta INTEGER NOT NULL, " +
                            "palabra TEXT, " +
                            "recordo INTEGER NOT NULL, " +
                            "fecha INTEGER NOT NULL)");}};
    public static AppDatabase getInstance(Context ctx) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    ctx.getApplicationContext(),
                                    AppDatabase.class,
                                    "zaikoling.db"
                            ).addMigrations(
                                    MIGRATION_1_2,
                                    MIGRATION_2_3,
                                    MIGRATION_3_4,
                                    MIGRATION_4_5).build();}}}
        return INSTANCE;}}
