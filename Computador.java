package br.com.joaocarloslima.store.model;

public class Computador {

    private PlacaMae placaMae;
    private Cpu cpu;
    private Ram ram;
    private Fonte fonte;

    public Computador(PlacaMae placaMae, Cpu cpu, Ram ram, Fonte fonte) {
        this.placaMae = placaMae;
        this.cpu = cpu;
        this.ram = ram;
        this.fonte = fonte;
    }

    public String status() {

        // Verifica componentes faltando
        if (placaMae == null || cpu == null || ram == null || fonte == null) {
            return "Computador incompleto";
        }

        // Compatibilidade CPU
        if (!placaMae.compativel(cpu)) {
            return "Incompatibilidade entre CPU e Placa Mãe";
        }

        // Compatibilidade RAM
        if (!placaMae.compativel(ram)) {
            return "Incompatibilidade entre RAM e Placa Mãe";
        }

        // Consumo total
        int consumoTotal =
                placaMae.getConsumo()
                        + cpu.getConsumo()
                        + ram.getConsumo();

        // Fonte insuficiente
        if (consumoTotal > fonte.getPotencia()) {
            return "Fonte insuficiente para o sistema";
        }

        return "Computador completo e funcionando";
    }

    public double precoTotal() {

        double total = 0;

        if (placaMae != null) {
            total += placaMae.getPreco();
        }

        if (cpu != null) {
            total += cpu.getPreco();
        }

        if (ram != null) {
            total += ram.getPreco();
        }

        if (fonte != null) {
            total += fonte.getPreco();
        }

        return total;
    }
}
