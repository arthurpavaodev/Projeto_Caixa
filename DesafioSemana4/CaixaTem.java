package DesafioSemana4;

import javax.swing.*;

public class CaixaTem {

    public static void main(String[] args) {
            double totalCompra = 0.0;
            boolean executando = true;

            while (executando) {
                String opcao = JOptionPane.showInputDialog("===MENU CAIXA===\n" + "1-Registrar produto\n" + "2-Finalizar compra\n" + "3-SAIR");
                if (opcao == null) continue;
                switch (opcao) {
                    case "1":
                        while (true){
                            String valorBCT = JOptionPane.showInputDialog("Digite o valor do produto: ");
                            if (valorBCT == null) break;
                            try {
                                double valor = Double.parseDouble(valorBCT);
                                if (valor < 0) {
                                    JOptionPane.showMessageDialog(null, "ERRO: Valor não pode ser negativo!");
                                }else {
                                    totalCompra += valor;
                                    JOptionPane.showMessageDialog(null, "Produto registrado" + valor + "\nTotal Parcial" + totalCompra);
                                    break;
                                }
                            }catch (NumberFormatException e){
                                JOptionPane.showMessageDialog(null, "ERRO: Digite um número válido!");
                            }
                        }break;
                    case "2":
                        if (totalCompra == 0){
                            JOptionPane.showMessageDialog(null, "Nenhum produto cadrastrado!");
                        }
                        double totalfinal = totalCompra;
                        if (totalfinal > 100) {
                            totalfinal *= 0.9;
                        }

                        String[] formasPagamento = {"Dinheiro", "Cartão", "Pix"};
                        String forma = (String) JOptionPane.showInputDialog(null, "Escolha a forma de pagamento:", "Pgamento", JOptionPane.QUESTION_MESSAGE, null, formasPagamento, formasPagamento[0]);
                        if (forma == null) break;
                        if (forma.equals("Pix")) {
                            totalfinal *= 0.98;
                        } else if (forma.equals("Dinheiro")) {
                            boolean valorValido = false;
                            while (!valorValido) {
                                String pagoBCT = JOptionPane.showInputDialog("Total a pagar: " + totalfinal + "\nDigite o valor pago:");
                                if (pagoBCT == null) break;
                                try {
                                    double pago = Double.parseDouble(pagoBCT);
                                    if (pago > totalfinal) {
                                        JOptionPane.showMessageDialog(null, "Valor insuficiente!");
                                    }else {
                                        double troco = pago - totalfinal;
                                        JOptionPane.showMessageDialog(null, "Total: " + totalCompra + "\nDesconto aplicado: " + (totalCompra - totalfinal) + "Valor pago: " + pago + "\nTroco: " + troco);
                                        valorValido = true;
                                    }
                                } catch (NumberFormatException e) {
                                    JOptionPane.showMessageDialog(null, "ERRO: Digite um número válido!");
                                }
                            }
                        }
                        if (!forma.equals("Dinheiro")) {
                            JOptionPane.showMessageDialog(null, "Total: " + totalCompra + "\nDesconto aplicados: " + (totalCompra - totalfinal) + "\nValor Final: " + totalfinal + "\nPagamento via " + forma);
                        }
                        int novaCompra = JOptionPane.showConfirmDialog(null, "Quer fazer uma nova compra?", "Nova compra", JOptionPane.YES_NO_OPTION);
                        if (novaCompra == JOptionPane.YES_OPTION) {
                            totalCompra = 0.0;
                        } else {
                          totalCompra = 0.0;
                        }
                        break;
                    case "3":
                        int confirmar = JOptionPane.showConfirmDialog(null, "Tem certeza que quer sair?", "Confirmar", JOptionPane.YES_NO_OPTION);
                        if (confirmar == JOptionPane.YES_OPTION) {
                            executando = false;
                        }
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Opção Invalida!");
                }
            }
    }
}