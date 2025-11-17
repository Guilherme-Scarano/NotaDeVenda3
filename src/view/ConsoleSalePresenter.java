package view;

import java.time.LocalDate;
import model.Sale;
import model.SaleItem;
import model.SalePresenter;
import model.ProductData;
import model.DBMock;

public class ConsoleSalePresenter implements SalePresenter {

    @Override
    public void show(Sale sale) {

        System.out.println("Nota de Venda - " + LocalDate.now());

        System.out.printf("%-15s %-10s %-10s %-10s %-10s\n",
                "Produto", "Preço", "Quantidade", "Total", "Estoque");

        for (SaleItem item : sale.getItems()) {

            String code = item.getProduct().getCode();
            ProductData data = DBMock.selectProduct(code);

            String desc = item.getProduct().getDescription();
            if (desc.length() > 15)
                desc = desc.substring(0, 15);

            System.out.printf("%-15s %-10.2f %-10d %-10.2f %-10d\n",
                    desc,
                    item.getProduct().getPrice(),
                    item.getAmount(),
                    item.getTotalAmount(),
                    data.stock // ESTOQUE ATUALIZADO
            );
        }

        System.out.printf("%37s %.2f\n",
                "Total",
                sale.getTotalAmount());

        System.out.printf("%37s %s\n",
                "Método de pagamento",
                sale.paymentMethod());

        System.out.printf("%37s %.2f\n",
                "Valor a ser pago",
                sale.valueToBePaid());
    }
}
